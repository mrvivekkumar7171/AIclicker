package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.event

sealed class DebugEventsStateContentUiState {

    data object Loading : DebugEventsStateContentUiState()

    data object Empty : DebugEventsStateContentUiState()

    data class Available(
        val groupsState: List<DebugEventGroupStateItem>,
    ) : DebugEventsStateContentUiState()
}

/** @param events the state of the events of the group, displayed below it when it is expanded. */
data class DebugEventGroupStateItem(
    val groupId: Long,
    val groupName: String,
    val isEnabled: Boolean,
    val haveChanged: Boolean,
    val isExpanded: Boolean,
    val events: List<DebugEventStateItem>,
)

data class DebugEventStateItem(
    val eventId: Long,
    val eventName: String,
    val isEnabled: Boolean,
    val haveChanged: Boolean,
)
