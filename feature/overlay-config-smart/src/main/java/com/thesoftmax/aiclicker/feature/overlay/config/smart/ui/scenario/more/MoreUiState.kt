package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.more

/**
 * State of the [MorePage].
 *
 * @param countersDescription the description of the counters field, with the number of counters.
 * @param isDebugViewEnabled true if the debug view is displayed while detecting.
 * @param isDebugReportEnabled true if a debug report is generated while detecting.
 * @param isDebugReportAvailable true if a debug report can be displayed.
 */
data class MoreUiState(
    val countersDescription: String,
    val isDebugViewEnabled: Boolean,
    val isDebugReportEnabled: Boolean,
    val isDebugReportAvailable: Boolean,
)
