package com.regram.messenger

import android.view.View
import com.exteragram.messenger.downloadOriginalPriorityOrder
import com.exteragram.messenger.largeQueueMaxActiveOperations
import com.exteragram.messenger.preferences.BasePreferencesActivity
import com.exteragram.messenger.smallQueueMaxActiveOperations
import org.telegram.messenger.LocaleController.getString
import org.telegram.messenger.R
import org.telegram.ui.Components.UItem
import org.telegram.ui.Components.UniversalAdapter
import java.util.ArrayList

class RegramPreferencesActivity : BasePreferencesActivity() {

    private val counts = intArrayOf(0, 1, 2, 3, 4, 6, 8)

    private fun labels(): Array<CharSequence> =
        Array(counts.size) { if (counts[it] == 0) getString(R.string.Default) else counts[it].toString() }

    private fun indexOf(value: Int): Int = counts.indexOf(value).coerceAtLeast(0)

    override fun getTitle(): String = "Regram"

    override fun fillItems(items: ArrayList<UItem>, adapter: UniversalAdapter) {
        val labels = labels()
        items.add(UItem.asHeader(getString(R.string.RegramDownloads)))
        items.add(UItem.asButton(LARGE, getString(R.string.RegramLargeDownloads), labels[indexOf(largeQueueMaxActiveOperations)]))
        items.add(UItem.asButton(SMALL, getString(R.string.RegramSmallDownloads), labels[indexOf(smallQueueMaxActiveOperations)]))
        items.add(UItem.asCheck(ORDER, getString(R.string.RegramDownloadOrder)).setChecked(downloadOriginalPriorityOrder))
        items.add(UItem.asShadow(getString(R.string.RegramDownloadsInfo)))
    }

    override fun onClick(item: UItem, view: View, position: Int, x: Float, y: Float) {
        when (item.id) {
            LARGE -> showListDialog(item, labels(), getString(R.string.RegramLargeDownloads), indexOf(largeQueueMaxActiveOperations)) { i ->
                largeQueueMaxActiveOperations = counts[i]
            }
            SMALL -> showListDialog(item, labels(), getString(R.string.RegramSmallDownloads), indexOf(smallQueueMaxActiveOperations)) { i ->
                smallQueueMaxActiveOperations = counts[i]
            }
            ORDER -> {
                downloadOriginalPriorityOrder = !downloadOriginalPriorityOrder
                listView.adapter?.update(true)
            }
        }
    }

    private companion object {
        const val LARGE = 1
        const val SMALL = 2
        const val ORDER = 3
    }
}
