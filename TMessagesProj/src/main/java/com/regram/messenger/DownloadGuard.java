package com.regram.messenger;

import android.os.Build;
import android.provider.Settings;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;

import java.io.File;
import java.io.RandomAccessFile;

/**
 * Protects partial downloads written without a sync on every write. While such a file has unsynced data, a marker with
 * the boot number lies next to it. A marker from another boot means the phone went down before the data reached the
 * disk: the partial files are deleted when the download is resumed.
 */
public class DownloadGuard {

    private static final long MIN_SIZE = 1024 * 1024;

    private final File marker;
    private boolean marked;

    private DownloadGuard(File temp) {
        marker = new File(temp.getPath() + ".boot");
    }

    /** Null for files that keep the synchronous writes: small, of unknown size, or on Android without a boot counter. */
    public static DownloadGuard create(File temp, long totalSize) {
        return Build.VERSION.SDK_INT >= 24 && totalSize > MIN_SIZE ? new DownloadGuard(temp) : null;
    }

    private static int bootCount() {
        return Settings.Global.getInt(ApplicationLoader.applicationContext.getContentResolver(), Settings.Global.BOOT_COUNT, 0);
    }

    /** Deletes the partial files if they are left broken. */
    public static void discardIfBroken(File temp, File... related) {
        final File marker = new File(temp.getPath() + ".boot");
        if (Build.VERSION.SDK_INT < 24 || !marker.exists()) {
            return;
        }
        try (RandomAccessFile file = new RandomAccessFile(marker, "r")) {
            if (file.length() == 4 && file.readInt() == bootCount()) {
                return; // same boot: the written data is still in the page cache
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
        temp.delete();
        for (File file : related) {
            if (file != null) {
                file.delete();
            }
        }
        marker.delete();
    }

    /** Call before writing. */
    public void markUnsynced() {
        if (marked) {
            return;
        }
        try (RandomAccessFile file = new RandomAccessFile(marker, "rw")) {
            file.writeInt(bootCount());
            file.getFD().sync();
            marked = true;
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    /** Puts the data on disk and removes the marker. A null stream is already closed or unused. */
    public void sync(RandomAccessFile... streams) {
        if (!marked) {
            return;
        }
        try {
            for (RandomAccessFile stream : streams) {
                if (stream != null) {
                    stream.getFD().sync();
                }
            }
            marker.delete();
            marked = false;
        } catch (Exception e) {
            FileLog.e(e);
        }
    }
}
