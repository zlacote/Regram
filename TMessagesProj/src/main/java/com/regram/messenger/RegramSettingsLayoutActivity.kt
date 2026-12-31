package com.regram.messenger

import android.content.Context
import android.view.View
import com.exteragram.messenger.preferences.BasePreferencesActivity
import org.telegram.messenger.LocaleController.getString
import org.telegram.messenger.R
import org.telegram.ui.Components.UItem
import org.telegram.ui.Components.UniversalAdapter
import java.util.ArrayList

class RegramSettingsLayoutActivity : BasePreferencesActivity() {

    override fun getTitle(): String = getString(R.string.RegramSettingsLayout)

    override fun createView(context: Context): View {
        val view = super.createView(context)
        listView.allowReorder(true)
        listView.listenReorder { _, items ->
            RegramPrefs.settingsOrder = items.map { it.id - BASE }
        }
        return view
    }

    override fun fillItems(items: ArrayList<UItem>, adapter: UniversalAdapter) {
        val hidden = RegramPrefs.settingsHidden
        fun row(id: Int) = UItem.asCheck(BASE + id, SettingsLayout.title(id)).setChecked(id !in hidden)

        adapter.whiteSectionStart()
        adapter.reorderSectionStart()
        SettingsLayout.orderedIds().forEach { items.add(row(it)) }
        adapter.reorderSectionEnd()
        adapter.whiteSectionEnd()
        items.add(UItem.asShadow(getString(R.string.RegramSettingsLayoutInfo)))
        SettingsLayout.others.forEach { items.add(row(it)) }
        items.add(UItem.asShadow())
    }

    override fun onClick(item: UItem, view: View, position: Int, x: Float, y: Float) {
        val id = item.id - BASE
        val hidden = RegramPrefs.settingsHidden
        RegramPrefs.settingsHidden = if (id in hidden) hidden - id else hidden + id
        listView.adapter?.update(true)
    }

    private companion object {
        const val BASE = 100
    }
}
