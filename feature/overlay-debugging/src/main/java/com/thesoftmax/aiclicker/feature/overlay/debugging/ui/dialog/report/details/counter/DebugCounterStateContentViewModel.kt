package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.counter

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugEventOccurrenceCounterState
import com.thesoftmax.aiclicker.core.smart.debugging.domain.usecase.GetDebugOccurrenceAllCounterStateUseCase
import com.thesoftmax.aiclicker.feature.overlay.debugging.R
import com.thesoftmax.aiclicker.feature.overlay.debugging.domain.usecase.GetOccurrenceEventUseCase
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.DebugReportEventOccurrenceDetailsDestination
import com.thesoftmax.aiclicker.feature.overlay.debugging.utils.toNaturalDisplayString

import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [DebugCounterStatePage]. */
@OverlayViewModel
class DebugCounterStateContentViewModel @Inject constructor(
    @param:ApplicationContext private val context: Context,
    destination: OverlayDestination,
    getOccurrenceEvent: GetOccurrenceEventUseCase,
    getAllCounterState: GetDebugOccurrenceAllCounterStateUseCase,
) : ViewModel() {

    private val args = destination as DebugReportEventOccurrenceDetailsDestination

    val uiState: StateFlow<DebugCounterStateContentUiState> =
        flow {
            getOccurrenceEvent(args.scenarioId, args.occurrence) ?: return@flow
            emitAll(getAllCounterState(args.occurrence))
        }.map { states ->
            if (states.isEmpty()) DebugCounterStateContentUiState.Empty
            else DebugCounterStateContentUiState.Available(states.toUiItems())
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = DebugCounterStateContentUiState.Loading,
        )

    private fun List<DebugEventOccurrenceCounterState>.toUiItems(): List<CounterStateItem> =
        map { state ->
            CounterStateItem(
                counterName = state.counterName,
                valueText = state.toValueDisplayText(),
            )
        }

    private fun DebugEventOccurrenceCounterState.toValueDisplayText(): String {
        val oldValue = previousValue
        return if (oldValue == null) {
            context.getString(R.string.item_counter_state_value_same, currentValue.toNaturalDisplayString())
        } else {
            context.getString(
                R.string.item_counter_state_value_changed,
                oldValue.toNaturalDisplayString(),
                currentValue.toNaturalDisplayString(),
            )
        }
    }
}
