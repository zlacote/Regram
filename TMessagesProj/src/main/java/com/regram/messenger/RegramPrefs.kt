package com.regram.messenger

import android.content.SharedPreferences
import org.telegram.messenger.MessagesController

/** Settings of the Regram screens. */
object RegramPrefs {
    private val prefs: SharedPreferences get() = MessagesController.getGlobalMainSettings()

    @JvmStatic
    var fullScreen: Boolean
        get() = prefs.getBoolean("regramFullScreen", false)
        set(value) = prefs.edit().putBoolean("regramFullScreen", value).apply()

    var bannerBlur: Int
        get() = prefs.getInt("regramBannerBlur", 0)
        set(value) = prefs.edit().putInt("regramBannerBlur", value).apply()

    var bannerDim: Int
        get() = prefs.getInt("regramBannerDim", 2)
        set(value) = prefs.edit().putInt("regramBannerDim", value).apply()

    var settingsOrder: List<Int>
        get() = prefs.getString("regramSettingsOrder", "")!!.split(',').mapNotNull { it.toIntOrNull() }
        set(value) = prefs.edit().putString("regramSettingsOrder", value.joinToString(",")).apply()

    var settingsHidden: Set<Int>
        get() = prefs.getString("regramSettingsHidden", "")!!.split(',').mapNotNull { it.toIntOrNull() }.toSet()
        set(value) = prefs.edit().putString("regramSettingsHidden", value.joinToString(",")).apply()
}
