package com.regram.messenger

import org.telegram.messenger.LocaleController.getString
import org.telegram.messenger.R
import org.telegram.ui.Components.UItem
import org.telegram.ui.Components.UniversalAdapter
import org.telegram.ui.SettingsActivity

/** Which rows the main settings show, and in what order. The ids are those of SettingsActivity. */
object SettingsLayout {

    /** The only block that can be reordered. */
    private val ordered = listOf(1, 2, 3, 5, 6, 7, 8, 9, 10)

    val others = listOf(-1, 11, 12, 13, 15, 16, 17, 18, 23, 19)

    fun orderedIds(): List<Int> {
        val saved = RegramPrefs.settingsOrder.filter { it in ordered }.distinct()
        return saved + ordered.filter { it !in saved }
    }

    fun title(id: Int): String = getString(
        when (id) {
            -1 -> R.string.Preferences
            1 -> R.string.SettingsAccount
            2 -> R.string.SettingsChat
            3 -> R.string.SettingsPrivacySecurity
            5 -> R.string.SettingsNotifications
            6 -> R.string.SettingsData
            7 -> R.string.SettingsFolders
            8 -> R.string.SettingsDevices
            9 -> R.string.SettingsPowerSaving
            10 -> R.string.SettingsLanguage
            11 -> R.string.TelegramPremium
            12 -> R.string.TelegramStars
            13 -> R.string.GramEarnings
            15 -> R.string.TelegramBusiness
            16 -> R.string.SendAGift
            17 -> R.string.AskAQuestion
            18 -> R.string.TelegramFAQ
            23 -> R.string.TelegramFeatures
            else -> R.string.PrivacyPolicy
        }
    )

    @JvmStatic
    fun apply(items: ArrayList<UItem>) {
        val hidden = RegramPrefs.settingsHidden
        val order = orderedIds()
        fun isRow(item: UItem) = item.instanceOf(SettingsActivity.SettingCell.Factory::class.java)

        items.removeAll { isRow(it) && it.id in hidden }
        val places = items.indices.filter { isRow(items[it]) && items[it].id in ordered }
        val rows = places.map { items[it] }.sortedBy { order.indexOf(it.id) }
        places.forEachIndexed { i, place -> items[place] = rows[i] }

        // headers and separators left without rows
        var i = items.size - 1
        while (i >= 0) {
            val type = items[i].viewType
            val next = items.getOrNull(i + 1)?.viewType
            val orphan = type == UniversalAdapter.VIEW_TYPE_HEADER && (next == null || next == UniversalAdapter.VIEW_TYPE_SHADOW)
            val doubled = type == UniversalAdapter.VIEW_TYPE_SHADOW && next == UniversalAdapter.VIEW_TYPE_SHADOW
            if (orphan || doubled) items.removeAt(i)
            i--
        }
    }
}
