package com.regram.messenger

import org.telegram.messenger.LocaleController.getString
import org.telegram.messenger.R
import org.telegram.ui.Components.UItem
import org.telegram.ui.SettingsActivity

/** Which rows the main settings show, and in what order. The ids are those of SettingsActivity, 0 is a separator. */
object SettingsLayout {

    const val DIVIDER = 0
    const val REGRAM = -2

    val defaults = listOf(
        -2, -1, 0, 1, 2, 3, 5, 6, 7, 8, 9, 10, 0, 25, 0, 11, 12, 13, 15, 29, 16, 0, 17, 18, 23, 19, 0, 20, 21, 22
    )

    fun layout(): List<Int> {
        val hidden = hidden()
        val saved = RegramPrefs.settingsLayout.ifEmpty { defaults }.filter { it !in hidden }
        // rows that appeared after the layout was saved
        return saved + defaults.filter { it != DIVIDER && it !in saved && it !in hidden }
    }

    fun hidden(): List<Int> = RegramPrefs.settingsHidden.filter { it in defaults && it != DIVIDER }

    val isModified: Boolean get() = RegramPrefs.settingsLayout.isNotEmpty() || hidden().isNotEmpty()

    fun reset() {
        RegramPrefs.settingsLayout = emptyList()
        RegramPrefs.settingsHidden = emptyList()
    }

    fun title(id: Int): CharSequence = when (id) {
        -2 -> "Regram"
        -1 -> getString(R.string.Preferences)
        1 -> getString(R.string.SettingsAccount)
        2 -> getString(R.string.SettingsChat)
        3 -> getString(R.string.SettingsPrivacySecurity)
        5 -> getString(R.string.SettingsNotifications)
        6 -> getString(R.string.SettingsData)
        7 -> getString(R.string.SettingsFolders)
        8 -> getString(R.string.SettingsDevices)
        9 -> getString(R.string.SettingsPowerSaving)
        10 -> getString(R.string.SettingsLanguage)
        11 -> getString(R.string.TelegramPremium)
        12 -> getString(R.string.TelegramStars)
        13 -> getString(R.string.GramEarnings)
        15 -> getString(R.string.TelegramBusiness)
        16 -> getString(R.string.SendAGift)
        17 -> getString(R.string.AskAQuestion)
        18 -> getString(R.string.TelegramFAQ)
        19 -> getString(R.string.PrivacyPolicy)
        20 -> getString(R.string.DebugSendLogs)
        21 -> getString(R.string.DebugSendLastLogs)
        22 -> getString(R.string.DebugClearLogs)
        23 -> getString(R.string.TelegramFeatures)
        25 -> getString(R.string.WalletAttachMoney)
        else -> getString(R.string.WalletOnchainGiftTitle) // Gift Market
    }

    fun icon(id: Int): Int = when (id) {
        -2 -> R.drawable.msg_customize
        1 -> R.drawable.msg_openprofile
        2 -> R.drawable.msg_discussion
        3 -> R.drawable.msg_permissions
        5 -> R.drawable.msg_notifications
        6 -> R.drawable.msg_data
        7 -> R.drawable.msg_folders
        11, 12 -> R.drawable.msg_premium_liststar
        17, 18 -> R.drawable.msg_help
        else -> R.drawable.msg_settings_old
    }

    @JvmStatic
    fun apply(items: ArrayList<UItem>) {
        if (!isModified) return
        fun isRow(item: UItem) = item.instanceOf(SettingsActivity.SettingCell.Factory::class.java)
        val first = items.indexOfFirst { isRow(it) }
        val last = items.indexOfLast { isRow(it) }
        if (first < 0) return

        val rows = items.filter { isRow(it) }.associateBy { it.id }
        val result = ArrayList<UItem>(items.subList(0, first))
        var pendingDivider = false
        var added = false
        for (id in layout()) {
            if (id == DIVIDER) {
                pendingDivider = added
                continue
            }
            val row = rows[id] ?: continue
            if (pendingDivider) result.add(UItem.asShadow(null))
            pendingDivider = false
            added = true
            result.add(row)
        }
        // rows this list does not know yet stay visible
        result.addAll(rows.filterKeys { it !in defaults }.values)
        result.addAll(items.subList(last + 1, items.size))
        items.clear()
        items.addAll(result)
    }
}
