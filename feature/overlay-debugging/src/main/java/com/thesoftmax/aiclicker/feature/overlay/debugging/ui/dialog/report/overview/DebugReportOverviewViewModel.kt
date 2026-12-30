package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.overview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepository
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportOverview
import com.thesoftmax.aiclicker.feature.overlay.debugging.R
import com.thesoftmax.aiclicker.feature.overlay.debugging.domain.usecase.GetLastReportScenarioUseCase

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/** ViewModel for the [DebugReportOverviewPage]. */
@OverlayViewModel
class DebugReportOverviewViewModel @Inject constructor(
    debuggingRepository: DebuggingRepository,
    getLastReportScenario: GetLastReportScenarioUseCase,
) : ViewModel() {

    val uiState: StateFlow<DebugReportOverviewUiState> =
        combine(debuggingRepository.getLastReportOverview(), getLastReportScenario.scenario()) { overview, scenario ->
            overview.toUiState(scenario)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DebugReportOverviewUiState.Loading,
        )

    private fun DebugReportOverview?.toUiState(scenario: Scenario?): DebugReportOverviewUiState {
        if (this == null || scenario == null) return DebugReportOverviewUiState.NotAvailable

        return DebugReportOverviewUiState.Available(
            scenario = OverviewEntry(
                titleRes = R.string.input_field_label_scenario_name,
                value = scenario.name,
            ),
            totalDuration = OverviewEntry(
                titleRes = R.string.item_title_report_total_duration,
                value = duration.toString(),
            ),
            frameCount = OverviewEntry(
                titleRes = R.string.item_title_report_frame_processed,
                value = frameCount.toString(),
            ),
            averageFrameProcessingDuration = OverviewEntry(
                titleRes = R.string.item_title_report_avg_image_processing_duration,
                value = averageFrameProcessingDuration.toString(),
            ),
            eventFulfilledCount = OverviewEntry(
                titleRes = R.string.item_title_report_event_fulfilled,
                value = eventFulfilledCount.toString(),
            ),
        )
    }
}
