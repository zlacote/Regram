package com.regram.messenger

import android.os.Handler
import android.os.HandlerThread
import android.os.SystemClock
import org.telegram.messenger.ApplicationLoader
import org.telegram.messenger.DispatchQueue2
import org.telegram.messenger.FileLoader
import org.telegram.messenger.FileLog
import org.telegram.messenger.MessagesStorage
import org.telegram.messenger.UserConfig
import org.telegram.messenger.Utilities
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Finds what downloads wait for: pings the queues they go through and, when one does not answer, writes down
 * what its thread is doing.
 */
object QueueWatchdog {

    private const val PERIOD = 2000L
    private const val LIMIT = 3000L

    val report: File get() = File(ApplicationLoader.getFilesDirFixed(), "regram_queues.txt")

    private class Watch(val name: String, val queue: () -> DispatchQueue2) {
        var sentAt = 0L
        @Volatile var answered = true
        var reported = false
    }

    private var handler: Handler? = null

    @JvmStatic
    fun start() {
        if (handler != null) return
        val watches = listOf(
            Watch("stageQueue") { Utilities.stageQueue },
            Watch("globalQueue") { Utilities.globalQueue },
            Watch("storageQueue") { MessagesStorage.getInstance(UserConfig.selectedAccount).storageQueue },
            Watch("fileLoaderQueue") { FileLoader.getInstance(UserConfig.selectedAccount).fileLoaderQueue },
        )
        val thread = HandlerThread("regramWatchdog").apply { start() }
        val h = Handler(thread.looper)
        handler = h
        h.postDelayed(object : Runnable {
            override fun run() {
                watches.forEach { check(it) }
                h.postDelayed(this, PERIOD)
            }
        }, 10_000)
    }

    private fun check(watch: Watch) {
        try {
            val now = SystemClock.uptimeMillis() // stands still while the phone sleeps
            if (watch.answered) {
                watch.answered = false
                watch.reported = false
                watch.sentAt = now
                watch.queue().postRunnable { watch.answered = true }
            } else if (!watch.reported && now - watch.sentAt > LIMIT) {
                watch.reported = true
                write(watch)
            }
        } catch (e: Exception) {
            FileLog.e(e)
        }
    }

    private fun write(watch: Watch) {
        val thread: Thread = watch.queue()
        val time = SimpleDateFormat("dd.MM HH:mm:ss", Locale.US).format(Date())
        val text = StringBuilder("$time ${watch.name} is busy for more than ${LIMIT / 1000} s\n")
        thread.stackTrace.take(30).forEach { text.append("  at ").append(it).append('\n') }
        if (report.length() > 200_000) report.delete()
        report.appendText(text.toString())
    }
}
