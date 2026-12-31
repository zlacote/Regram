package com.regram.messenger

import android.content.Context
import android.view.View
import androidx.core.content.ContextCompat
import com.exteragram.messenger.preferences.BasePreferencesActivity
import org.telegram.messenger.LocaleController.getString
import org.telegram.messenger.R
import org.telegram.ui.Components.UItem
import org.telegram.ui.Components.UniversalAdapter
import java.util.ArrayList

/** The editor of the main settings, made like the one for the side menu. */
class RegramSettingsLayoutActivity : BasePreferencesActivity() {

    override fun getTitle(): String = getString(R.string.RegramSettingsLayout)

    override fun createView(context: Context): View {
        val view = super.createView(context)
        actionBar.createMenu().addItem(0, R.drawable.msg_reset).apply {
            contentDescription = getString(R.string.Reset)
            setOnClickListener {
                SettingsLayout.reset()
                refresh()
            }
        }
        listView.allowReorder(true)
        listView.listenReorder { section, items ->
            val ids = items.map { if (it.id <= DIVIDER_ID) SettingsLayout.DIVIDER else it.id - BASE }
            if (section == 0) RegramPrefs.settingsLayout = ids else RegramPrefs.settingsHidden = ids
        }
        return view
    }

    override fun fillItems(items: ArrayList<UItem>, adapter: UniversalAdapter) {
        val handle = ContextCompat.getDrawable(context, R.drawable.list_reorder)
        var dividers = 0
        fun row(id: Int) = (if (id == SettingsLayout.DIVIDER) {
            uButton(DIVIDER_ID - dividers++, getString(R.string.ArticleCommandDivider), icon = R.drawable.msg_block, searchable = false)
        } else {
            uButton(BASE + id, SettingsLayout.title(id), icon = SettingsLayout.icon(id), searchable = false)
        }).apply { object2 = handle }

        adapter.whiteSectionStart()
        items.add(UItem.asHeader(getString(R.string.MainMenuItems)))
        adapter.reorderSectionStart()
        SettingsLayout.layout().forEach { items.add(row(it)) }
        adapter.reorderSectionEnd()
        items.add(uButton(ADD, getString(R.string.MainMenuAddDivider), icon = R.drawable.msg_add, accent = true, searchable = false))
        adapter.whiteSectionEnd()
        items.add(UItem.asShadow(getString(R.string.RegramSettingsLayoutInfo)))

        val hidden = SettingsLayout.hidden()
        if (hidden.isNotEmpty()) {
            adapter.whiteSectionStart()
            items.add(UItem.asHeader(getString(R.string.MainMenuHiddenItems)))
            adapter.reorderSectionStart()
            hidden.forEach { items.add(row(it)) }
            adapter.reorderSectionEnd()
            adapter.whiteSectionEnd()
            items.add(UItem.asShadow(null))
        }
    }

    override fun onClick(item: UItem, view: View, position: Int, x: Float, y: Float) {
        val layout = ArrayList(SettingsLayout.layout())
        val hidden = ArrayList(SettingsLayout.hidden())
        when {
            item.id == ADD -> layout.add(SettingsLayout.DIVIDER)
            item.id <= DIVIDER_ID -> {
                var seen = 0
                val at = layout.indices.firstOrNull { layout[it] == SettingsLayout.DIVIDER && seen++ == DIVIDER_ID - item.id }
                if (at != null) layout.removeAt(at)
            }
            else -> {
                val id = item.id - BASE
                if (id == SettingsLayout.REGRAM) return // the way back to this screen
                if (layout.remove(id)) {
                    hidden.add(0, id)
                } else {
                    hidden.remove(id)
                    layout.add(id)
                }
            }
        }
        RegramPrefs.settingsHidden = hidden
        RegramPrefs.settingsLayout = layout
        refresh()
    }

    private fun refresh() {
        listView.hideSelector(false)
        listView.cancelClickRunnables(false)
        listView.adapter?.update(true)
    }

    private companion object {
        const val BASE = 100
        const val ADD = -1
        const val DIVIDER_ID = -1000
    }
}
