/*
 * This is the source code of Telegram for Android v. 1.3.x.
 * It is licensed under GNU GPL v. 2 or later.
 * You should have received a copy of the license in this archive (see LICENSE).
 *
 * Copyright Nikolai Kudashov, 2013-2018.
 */

package org.telegram.messenger;

import android.app.Service;
import org.telegram.ui.LaunchActivity;
import android.os.Build;
import android.content.pm.ServiceInfo;
import android.app.PendingIntent;
import android.app.NotificationManager;
import android.app.NotificationChannel;
import android.app.Notification;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.IBinder;

public class NotificationsService extends Service {

    @Override
    public void onCreate() {
        super.onCreate();
        // first: a start by startForegroundService has to be answered within seconds
        keepInForeground();
        ApplicationLoader.postInitApplication();
    }

    private void keepInForeground() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            return;
        }
        try {
            final String channelId = "regram_keep_alive";
            NotificationChannel channel = new NotificationChannel(channelId, getString(R.string.RegramKeepAliveChannel), NotificationManager.IMPORTANCE_MIN);
            channel.setShowBadge(false);
            getSystemService(NotificationManager.class).createNotificationChannel(channel);
            Notification notification = new Notification.Builder(this, channelId)
                    .setSmallIcon(R.drawable.notification)
                    .setContentTitle(getString(R.string.RegramKeepAliveText))
                    .setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, LaunchActivity.class), PendingIntent.FLAG_IMMUTABLE))
                    .setOngoing(true)
                    .setShowWhen(false)
                    .build();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                // dataSync is stopped by Android 15 after six hours
                startForeground(7777, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE);
            } else {
                startForeground(7777, notification);
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        return START_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onDestroy() {
        super.onDestroy();
        SharedPreferences preferences = MessagesController.getGlobalNotificationsSettings();
        if (preferences.getBoolean("pushService", true)) {
            Intent intent = new Intent("org.telegram.start");
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
        }
    }
}
