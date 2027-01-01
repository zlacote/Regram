package com.regram.messenger

import android.app.Activity
import android.content.Intent
import android.view.View
import com.exteragram.messenger.preferences.BasePreferencesActivity
import com.exteragram.messenger.telegramAiEditor
import org.telegram.messenger.LocaleController.getString
import org.telegram.messenger.R
import org.telegram.ui.Components.UItem
import org.telegram.ui.Components.UniversalAdapter
import java.util.ArrayList

class RegramAppearanceActivity : BasePreferencesActivity() {

    override fun getTitle(): String = getString(R.string.RegramAppearance)

    override fun fillItems(items: ArrayList<UItem>, adapter: UniversalAdapter) {
        items.add(UItem.asCheck(SYSTEM_THEME, getString(R.string.RegramSystemTheme)).setChecked(SystemTheme.isEnabled))
        items.add(UItem.asShadow(getString(
            if (SystemTheme.isSupported) R.string.RegramSystemThemeInfo else R.string.RegramSystemThemeUnsupported
        )))

        if (SystemTheme.isEnabled) {
            items.add(UItem.asCheck(MUTED, getString(R.string.RegramMutedColors)).setChecked(RegramPrefs.mutedColors))
        }
        items.add(UItem.asCheck(AMOLED, getString(R.string.RegramAmoled)).setChecked(RegramPrefs.amoled))
        items.add(UItem.asShadow(getString(R.string.RegramAmoledInfo)))

        items.add(UItem.asCheck(FULL_SCREEN, getString(R.string.RegramFullScreen)).setChecked(RegramPrefs.fullScreen))
        items.add(UItem.asShadow(getString(R.string.RegramFullScreenInfo)))

        items.add(UItem.asCheck(AI_BUTTON, getString(R.string.RegramHideAiButton)).setChecked(!telegramAiEditor))
        items.add(UItem.asCheck(MOVE_EMOJI, getString(R.string.RegramMoveEmoji)).setChecked(RegramPrefs.moveEmoji))
        items.add(UItem.asShadow(getString(R.string.RegramMoveEmojiInfo)))

        items.add(UItem.asHeader(getString(R.string.RegramAnimationSpeed)))
        items.add(UItem.asIntSlideView(1, 1, RegramPrefs.animationSpeed, 20, { "${it / 10}.${it % 10}x" }, {
            RegramPrefs.animationSpeed = it
            AnimationSpeed.apply()
        }).apply { id = SPEED })
        items.add(UItem.asShadow(null))

        items.add(UItem.asHeader(getString(R.string.RegramBanner)))
        items.add(UItem.asCheck(COVER, getString(R.string.RegramCoverBanner)).setChecked(RegramPrefs.coverBanner))
        items.add(UItem.asButton(BANNER_PICK, R.drawable.msg_photos, getString(R.string.RegramBannerPick)))
        if (Banner.isSet || RegramPrefs.coverBanner) {
            items.add(UItem.asButton(BANNER_REMOVE, R.drawable.msg_delete, getString(R.string.RegramBannerRemove)))
            items.add(UItem.asHeader(getString(R.string.RegramBannerBlur)))
            items.add(UItem.asIntSlideView(1, 0, RegramPrefs.bannerBlur, 25, { "$it" }, { RegramPrefs.bannerBlur = it }).apply {
                id = BANNER_BLUR
            })
            items.add(UItem.asHeader(getString(R.string.RegramBannerDim)))
            items.add(UItem.asIntSlideView(1, 0, RegramPrefs.bannerDim, 100, { "$it%" }, { RegramPrefs.bannerDim = it }).apply {
                id = BANNER_DIM
            })
        }
        items.add(UItem.asShadow(getString(R.string.RegramBannerInfo)))

        items.add(UItem.asButton(SETTINGS_LAYOUT, R.drawable.msg_settings, getString(R.string.RegramSettingsLayout)))
        items.add(UItem.asShadow())
    }

    override fun onClick(item: UItem, view: View, position: Int, x: Float, y: Float) {
        when (item.id) {
            SYSTEM_THEME -> if (SystemTheme.isSupported) SystemTheme.setEnabled(!SystemTheme.isEnabled)
            AI_BUTTON -> telegramAiEditor = !telegramAiEditor
            MOVE_EMOJI -> RegramPrefs.moveEmoji = !RegramPrefs.moveEmoji
            MUTED -> {
                RegramPrefs.mutedColors = !RegramPrefs.mutedColors
                SystemTheme.reload()
            }
            COVER -> RegramPrefs.coverBanner = !RegramPrefs.coverBanner
            AMOLED -> SystemTheme.setAmoled(!RegramPrefs.amoled)
            FULL_SCREEN -> {
                RegramPrefs.fullScreen = !RegramPrefs.fullScreen
                parentActivity?.let { FullScreen.apply(it) }
            }
            BANNER_PICK -> startActivityForResult(
                Intent(Intent.ACTION_GET_CONTENT).setType("*/*")
                    .putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("image/*", "video/*"))
                   .addCategory(Intent.CATEGORY_OPENABLE), PICK
            )
            BANNER_REMOVE -> Banner.remove()
            SETTINGS_LAYOUT -> presentFragment(RegramSettingsLayoutActivity())
        }
        listView.adapter?.update(true)
    }

    override fun onActivityResultFragment(requestCode: Int, resultCode: Int, data: Intent?) {
        val uri = data?.data
        if (requestCode == PICK && resultCode == Activity.RESULT_OK && uri != null) {
            Banner.set(uri)
            listView.adapter?.update(true)
        }
    }

    private companion object {
        const val PICK = 7301
        const val SYSTEM_THEME = 1
        const val FULL_SCREEN = 2
        const val BANNER_PICK = 3
        const val BANNER_REMOVE = 4
        const val BANNER_BLUR = 5
        const val BANNER_DIM = 6
        const val SETTINGS_LAYOUT = 7
        const val AMOLED = 8
        const val MUTED = 11
        const val COVER = 12
        const val SPEED = 13
        const val AI_BUTTON = 9
        const val MOVE_EMOJI = 10
    }
}
