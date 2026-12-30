package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.timeline.filter.events

/**
 * Ui state of the [FilteredEventsSelectorDialog].
 *
 * @param items the events of the scenario of the last debug report, empty if there is none.
 */
data class FilteredEventsSelectorUiState(
    val items: List<FilteredEventsSelectorItem>,
)

/** @param eventState true if the occurrences of the event are shown in the timeline, false if they are filtered. */
data class FilteredEventsSelectorItem(
    val eventId: Long,
    val eventName: String,
    val eventState: Boolean,
)
