package com.regram.messenger

import android.os.Build
import org.telegram.messenger.MessagesController
import org.telegram.messenger.NotificationCenter
import org.telegram.ui.ActionBar.Theme

/** The app theme taken from the phone: Material You colours, light and dark following the system. */
object SystemTheme {

    private const val LIGHT = "Monet Light"
    private const val DARK = "Monet Dark"
    private const val BLACK = "Monet Black"

    private val nightName: String get() = if (RegramPrefs.amoled) BLACK else DARK

    /** Reads the system colours again, for the theme on screen. */
    fun reload() {
        Theme.refreshMonetColors()
        if (Theme.isCurrentThemeMonet() || Theme.isCurrentAccentMonet()) {
            Theme.applyTheme(Theme.getActiveTheme(), Theme.isCurrentThemeNight())
        }
    }

    /** Switches the night theme between the grey and the black one. */
    fun setAmoled(amoled: Boolean) {
        val wasEnabled = isEnabled
        RegramPrefs.amoled = amoled
        if (!wasEnabled) return
        val night = Theme.getTheme(nightName) ?: return
        val isNightNow = Theme.getActiveTheme().isDark
        Theme.setCurrentNightTheme(night)
        Theme.saveAutoNightThemeConfig()
        if (isNightNow) {
            NotificationCenter.getGlobalInstance()
                .postNotificationName(NotificationCenter.needSetDayNightTheme, night, true, null, -1)
        }
    }

    val isSupported: Boolean get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    val isEnabled: Boolean
        get() = Theme.selectedAutoNightType == Theme.AUTO_NIGHT_TYPE_SYSTEM &&
            Theme.getCurrentTheme()?.name == LIGHT && Theme.getCurrentNightTheme()?.name.let { it == DARK || it == BLACK }

    fun setEnabled(enabled: Boolean) {
        val prefs = MessagesController.getGlobalMainSettings()
        val day: Theme.ThemeInfo
        val night: Theme.ThemeInfo
        val autoNight: Int
        if (enabled) {
            prefs.edit()
                .putString("regramPreviousDay", Theme.getCurrentTheme().key)
                .putString("regramPreviousNight", Theme.getCurrentNightTheme()?.key)
                .putInt("regramPreviousAutoNight", Theme.selectedAutoNightType)
                .apply()
            day = Theme.getTheme(LIGHT) ?: return
            night = Theme.getTheme(nightName) ?: return
            autoNight = Theme.AUTO_NIGHT_TYPE_SYSTEM
        } else {
            day = Theme.getTheme(prefs.getString("regramPreviousDay", "Blue")) ?: Theme.getTheme("Blue") ?: return
            night = Theme.getTheme(prefs.getString("regramPreviousNight", "Night")) ?: Theme.getTheme("Night") ?: return
            autoNight = prefs.getInt("regramPreviousAutoNight", Theme.AUTO_NIGHT_TYPE_NONE)
        }
        Theme.selectedAutoNightType = autoNight
        Theme.setCurrentNightTheme(night)
        NotificationCenter.getGlobalInstance()
            .postNotificationName(NotificationCenter.needSetDayNightTheme, day, false, null, -1)
        Theme.saveAutoNightThemeConfig()
        Theme.checkAutoNightThemeConditions(true)
    }
}
