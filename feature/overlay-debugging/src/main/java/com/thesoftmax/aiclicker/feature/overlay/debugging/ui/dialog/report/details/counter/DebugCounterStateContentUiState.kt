package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.counter

sealed class DebugCounterStateContentUiState {

    data object Loading : DebugCounterStateContentUiState()

    data object Empty : DebugCounterStateContentUiState()

    data class Available(
        val countersState: List<CounterStateItem>,
    ) : DebugCounterStateContentUiState()
}

/** @param valueText the value of the counter, with its previous value if it was changed by the occurrence. */
data class CounterStateItem(
    val counterName: String,
    val valueText: String,
)
