package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.timeline

import androidx.annotation.DrawableRes
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportEventOccurrence


sealed interface DebugReportTimelineUiState {

    data object Loading : DebugReportTimelineUiState
    data object NotAvailable : DebugReportTimelineUiState
    data object Empty: DebugReportTimelineUiState
    data class Available(
        val eventsOccurrences: List<DebugReportTimelineEventOccurrenceItem>,
        val durationMs: Long,
    ) : DebugReportTimelineUiState

}

data class DebugReportTimelineEventOccurrenceItem(
    val id: Int,
    val scenarioId: Long,
    val eventName: String,
    @field:DrawableRes val eventNameIconRes: Int,
    val kind: DebugReportTimelineOccurrenceKind,
    /** True if this occurrence can be clicked to display its details. */
    val hasDetails: Boolean,
    val timeText: String,
    val occurrenceText: String,
    val conditionsText: String,
    val actions: List<DebugReportTimelineEventActionItem>,
    val occurrence: DebugReportEventOccurrence,
)

/** Defines the color of an occurrence in the timeline. */
enum class DebugReportTimelineOccurrenceKind {
    EVENT,
    HOLD,
    RELEASE,
}

data class DebugReportTimelineEventActionItem(
    val id: Int,
    @field:DrawableRes val iconRes: Int,
)
