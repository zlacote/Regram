package com.regram.messenger

import android.view.View
import com.exteragram.messenger.preferences.BasePreferencesActivity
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
    }

    override fun onClick(item: UItem, view: View, position: Int, x: Float, y: Float) {
        if (item.id == SYSTEM_THEME && SystemTheme.isSupported) {
            SystemTheme.setEnabled(!SystemTheme.isEnabled)
            listView.adapter?.update(true)
        }
    }

    private companion object {
        const val SYSTEM_THEME = 1
    }
}
