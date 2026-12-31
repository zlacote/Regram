package com.regram.messenger

import android.content.Context
import android.os.Build
import android.view.View
import com.exteragram.messenger.continueLists
import com.exteragram.messenger.preferences.BasePreferencesActivity
import com.exteragram.messenger.preferences.components.HeaderSettingsCell
import org.telegram.messenger.AndroidUtilities
import org.telegram.messenger.ApplicationLoader
import org.telegram.messenger.BuildVars
import org.telegram.messenger.LocaleController.getString
import org.telegram.messenger.R
import org.telegram.messenger.browser.Browser
import org.telegram.ui.ActionBar.ActionBar
import org.telegram.ui.Components.UItem
import org.telegram.ui.Components.UniversalAdapter
import java.util.ArrayList

class RegramPreferencesActivity : BasePreferencesActivity() {

    private lateinit var header: HeaderSettingsCell

    override fun onResume() {
        super.onResume()
        listView?.adapter?.update(true) // back from the system battery dialog
    }

    override fun getTitle(): String = "Regram"
    override fun needHideTitle(): Boolean = true

    override fun createView(context: Context): View {
        header = HeaderSettingsCell(context, "Regram", R.drawable.ic_foreground, R.drawable.ic_foreground_solid)
        val code = ApplicationLoader.applicationContext.packageManager
            .getPackageInfo(ApplicationLoader.applicationContext.packageName, 0).versionCode
        header.subtitleTextView.text = "Regram 1.0 ($code)\nTelegram ${BuildVars.BUILD_VERSION_STRING} · exteraGram 13.2.2"
        return super.createView(context)
    }

    override fun fillItems(items: ArrayList<UItem>, adapter: UniversalAdapter) {
        items.add(UItem.asCustomShadow(header, 218))
        items.add(UItem.asHeader(getString(R.string.Categories)))
        items.add(UItem.asButton(APPEARANCE, R.drawable.msg_theme, getString(R.string.RegramAppearance)))
        items.add(UItem.asButton(DOWNLOADS, R.drawable.msg_download, getString(R.string.RegramDownloads)))
        items.add(UItem.asShadow())
        items.add(UItem.asCheck(LISTS, getString(R.string.RegramContinueLists)).setChecked(continueLists))
        items.add(UItem.asShadow(getString(R.string.RegramContinueListsInfo)))
        items.add(UItem.asCheck(BACKGROUND, getString(R.string.RegramBackground)).setChecked(BackgroundWork.isEnabled))
        if (!BackgroundWork.isUnrestricted) {
            items.add(UItem.asButton(BATTERY, R.drawable.msg_settings, getString(R.string.RegramBattery)))
        }
        if (BackgroundWork.isEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            items.add(UItem.asButton(HIDE_NOTIFICATION, R.drawable.msg_mute, getString(R.string.RegramHideNotification)))
        }
        items.add(UItem.asShadow(getString(R.string.RegramBackgroundInfo)))
        items.add(UItem.asHeader(getString(R.string.Links)))
        items.add(UItem.asButton(SOURCE, R.drawable.msg_link2, getString(R.string.SourceCode)))
        items.add(UItem.asButton(BASED_ON, R.drawable.msg_info, "Based on exteraGram"))
        items.add(UItem.asShadow())
    }

    override fun onClick(item: UItem, view: View, position: Int, x: Float, y: Float) {
        when (item.id) {
            DOWNLOADS -> presentFragment(RegramDownloadsActivity())
            APPEARANCE -> presentFragment(RegramAppearanceActivity())
            LISTS -> {
                continueLists = !continueLists
                listView.adapter?.update(true)
            }
            BACKGROUND -> {
                BackgroundWork.setEnabled(!BackgroundWork.isEnabled)
                listView.adapter?.update(true)
            }
            BATTERY -> BackgroundWork.askUnrestricted(parentActivity)
            HIDE_NOTIFICATION -> BackgroundWork.openNotificationSettings(parentActivity)
            SOURCE -> Browser.openUrl(parentActivity, "https://github.com/zlacote/regram")
            BASED_ON -> Browser.openUrl(parentActivity, "https://github.com/exteraSquad/exteraGram")
        }
    }

    override fun getListTopPadding(topInset: Int): Int =
        topInset + ActionBar.getCurrentActionBarHeight() - AndroidUtilities.dp(20f)

    private companion object {
        const val DOWNLOADS = 1
        const val SOURCE = 2
        const val BASED_ON = 3
        const val APPEARANCE = 4
        const val LISTS = 5
        const val BACKGROUND = 6
        const val BATTERY = 7
        const val HIDE_NOTIFICATION = 8
    }
}
