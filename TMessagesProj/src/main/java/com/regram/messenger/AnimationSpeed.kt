package com.regram.messenger

import android.animation.ValueAnimator
import android.provider.Settings
import org.telegram.messenger.ApplicationLoader
import org.telegram.messenger.FileLog

/** Speeds the animations of this app up or down, on top of the system setting. */
object AnimationSpeed {

    private var applied = false

    @JvmStatic
    fun apply() {
        val speed = RegramPrefs.animationSpeed
        if (speed == 10 && !applied) return
        try {
            val system = Settings.Global.getFloat(
                ApplicationLoader.applicationContext.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f
            )
            ValueAnimator::class.java.getMethod("setDurationScale", Float::class.javaPrimitiveType)
                .invoke(null, system * 10f / speed)
            applied = speed != 10
        } catch (e: Exception) {
            FileLog.e(e)
        }
    }

    /** For the animations that keep their own clock. */
    @JvmStatic
    fun duration(millis: Long): Long = millis * 10 / RegramPrefs.animationSpeed
}
