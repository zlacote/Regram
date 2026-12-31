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

    /** 0..25 */
    var bannerBlur: Int
        get() = prefs.getInt("regramBannerBlurRadius", 0)
        set(value) = prefs.edit().putInt("regramBannerBlurRadius", value).apply()

    /** percent */
    var bannerDim: Int
        get() = prefs.getInt("regramBannerDimPercent", 40)
        set(value) = prefs.edit().putInt("regramBannerDimPercent", value).apply()

    var bannerAnimated: Boolean
        get() = prefs.getBoolean("regramBannerAnimated", false)
        set(value) = prefs.edit().putBoolean("regramBannerAnimated", value).apply()

    @JvmStatic
    var moveEmoji: Boolean
        get() = prefs.getBoolean("regramMoveEmoji", true)
        set(value) = prefs.edit().putBoolean("regramMoveEmoji", value).apply()

    var amoled: Boolean
        get() = prefs.getBoolean("regramAmoled", false)
        set(value) = prefs.edit().putBoolean("regramAmoled", value).apply()

    /** Empty while the main settings keep their own order. 0 is a separator. */
    var settingsLayout: List<Int>
        get() = prefs.getString("regramSettingsLayout", "")!!.split(',').mapNotNull { it.toIntOrNull() }
        set(value) = prefs.edit().putString("regramSettingsLayout", value.joinToString(",")).apply()

    var settingsHidden: List<Int>
        get() = prefs.getString("regramSettingsHiddenRows", "")!!.split(',').mapNotNull { it.toIntOrNull() }
        set(value) = prefs.edit().putString("regramSettingsHiddenRows", value.joinToString(",")).apply()
}
