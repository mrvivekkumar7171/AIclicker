package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.overview

import androidx.annotation.StringRes


sealed interface DebugReportOverviewUiState {

    data object Loading : DebugReportOverviewUiState
    data object NotAvailable : DebugReportOverviewUiState
    data class Available(
        val scenario: OverviewEntry,
        val totalDuration: OverviewEntry,
        val frameCount: OverviewEntry,
        val averageFrameProcessingDuration: OverviewEntry,
        val eventFulfilledCount: OverviewEntry,
    ) : DebugReportOverviewUiState
}

data class OverviewEntry(
    @field:StringRes val titleRes: Int,
    val value: String,
)