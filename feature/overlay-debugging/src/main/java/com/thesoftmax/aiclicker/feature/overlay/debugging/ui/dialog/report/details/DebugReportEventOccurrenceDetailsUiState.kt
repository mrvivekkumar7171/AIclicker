package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.feature.overlay.debugging.R

/**
 * @param dialogTitle the name of the event of the occurrence, empty while it is loading.
 * @param pages the pages displayed for the occurrence. A single page is displayed without navigation.
 */
data class DebugReportEventOccurrenceUiState(
    val dialogTitle: String,
    val pages: List<DebugReportEventOccurrencePage>,
)

enum class DebugReportEventOccurrencePage(@param:DrawableRes val icon: Int, @param:StringRes val label: Int) {
    CONDITIONS(R.drawable.ic_condition, R.string.menu_item_debug_event_occurrence_conditions),
    EVENTS_STATE(R.drawable.ic_action_toggle_event, R.string.menu_item_debug_event_occurrence_events_state),
    COUNTERS(R.drawable.ic_action_change_counter, R.string.menu_item_debug_event_occurrence_counters),
}
