package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportEventOccurrence
import com.thesoftmax.aiclicker.feature.overlay.debugging.domain.usecase.GetOccurrenceEventUseCase

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [DebugReportEventOccurrenceDetailsScreen]. */
@OverlayViewModel
class DebugReportEventOccurrenceDetailsViewModel @Inject constructor(
    destination: OverlayDestination,
    getOccurrenceEvent: GetOccurrenceEventUseCase,
) : ViewModel() {

    private val args = destination as DebugReportEventOccurrenceDetailsDestination

    /** The release of a held event only depends on its conditions, the other pages are not relevant. */
    private val pages: List<DebugReportEventOccurrencePage> =
        if (args.occurrence is DebugReportEventOccurrence.HeldEventCheck) listOf(DebugReportEventOccurrencePage.CONDITIONS)
        else DebugReportEventOccurrencePage.entries

    val uiState: StateFlow<DebugReportEventOccurrenceUiState> =
        flow {
            val event = getOccurrenceEvent(args.scenarioId, args.occurrence) ?: return@flow
            emit(DebugReportEventOccurrenceUiState(dialogTitle = event.name, pages = pages))
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = DebugReportEventOccurrenceUiState(dialogTitle = "", pages = pages),
        )
}
