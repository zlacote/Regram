package com.regram.messenger

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import org.telegram.messenger.ApplicationLoader
import org.telegram.messenger.FileLog
import org.telegram.messenger.MessagesController
import org.telegram.messenger.UserConfig
import org.telegram.tgnet.ConnectionsManager

/** A permanent connection to Telegram: the keep-alive service and the background connection together. */
object BackgroundWork {

    val isEnabled: Boolean
        get() = MessagesController.getGlobalNotificationsSettings().getBoolean("pushService", true) &&
            ConnectionsManager.getInstance(UserConfig.selectedAccount).isPushConnectionEnabled

    fun setEnabled(enabled: Boolean) {
        MessagesController.getGlobalNotificationsSettings().edit()
            .putBoolean("pushService", enabled)
            .putBoolean("pushConnection", enabled)
            .apply()
        for (account in 0 until UserConfig.MAX_ACCOUNT_COUNT) {
            if (UserConfig.getInstance(account).isClientActivated) {
                ConnectionsManager.getInstance(account).setPushConnectionEnabled(enabled)
            }
        }
        ApplicationLoader.startPushService()
    }

    /** The service goes on working with its notification category turned off. */
    fun openNotificationSettings(activity: Activity) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        try {
            activity.startActivity(
                Intent(Settings.ACTION_CHANNEL_NOTIFICATION_SETTINGS)
                    .putExtra(Settings.EXTRA_APP_PACKAGE, activity.packageName)
                    .putExtra(Settings.EXTRA_CHANNEL_ID, "regram_keep_alive")
            )
        } catch (e: Exception) {
            FileLog.e(e)
        }
    }

    val isUnrestricted: Boolean
        get() = Build.VERSION.SDK_INT < Build.VERSION_CODES.M ||
            ApplicationLoader.applicationContext.getSystemService(PowerManager::class.java)
                .isIgnoringBatteryOptimizations(ApplicationLoader.applicationContext.packageName)

    /** Without this Android may stop the connection while the phone sleeps. */
    @SuppressLint("BatteryLife")
    fun askUnrestricted(activity: Activity) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return
        try {
            activity.startActivity(
                Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:" + activity.packageName))
            )
        } catch (e: Exception) {
            FileLog.e(e)
        }
    }
}
