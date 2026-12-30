package com.regram.messenger

import android.content.Context
import android.view.View
import com.exteragram.messenger.preferences.BasePreferencesActivity
import com.exteragram.messenger.preferences.components.HeaderSettingsCell
import org.telegram.messenger.AndroidUtilities
import org.telegram.messenger.LocaleController.getString
import org.telegram.messenger.R
import org.telegram.messenger.browser.Browser
import org.telegram.ui.ActionBar.ActionBar
import org.telegram.ui.Components.UItem
import org.telegram.ui.Components.UniversalAdapter
import java.util.ArrayList

class RegramPreferencesActivity : BasePreferencesActivity() {

    private lateinit var header: HeaderSettingsCell

    override fun getTitle(): String = "Regram"
    override fun needHideTitle(): Boolean = true

    override fun createView(context: Context): View {
        header = HeaderSettingsCell(context, "Regram", R.drawable.ic_foreground, R.drawable.ic_foreground_solid)
        return super.createView(context)
    }

    override fun fillItems(items: ArrayList<UItem>, adapter: UniversalAdapter) {
        items.add(UItem.asCustomShadow(header, 198))
        items.add(UItem.asHeader(getString(R.string.Categories)))
        items.add(UItem.asButton(DOWNLOADS, R.drawable.msg_download, getString(R.string.RegramDownloads)))
        items.add(UItem.asShadow())
        items.add(UItem.asHeader(getString(R.string.Links)))
        items.add(UItem.asButton(SOURCE, R.drawable.msg_link2, getString(R.string.SourceCode)))
        items.add(UItem.asShadow())
    }

    override fun onClick(item: UItem, view: View, position: Int, x: Float, y: Float) {
        when (item.id) {
            DOWNLOADS -> presentFragment(RegramDownloadsActivity())
            SOURCE -> Browser.openUrl(parentActivity, "https://github.com/zlacote/regram")
        }
    }

    override fun getListTopPadding(topInset: Int): Int =
        topInset + ActionBar.getCurrentActionBarHeight() - AndroidUtilities.dp(20f)

    private companion object {
        const val DOWNLOADS = 1
        const val SOURCE = 2
    }
}
