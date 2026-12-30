package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.selection

/**
 * State of the [CounterSelectionDialog].
 *
 * @param counters the counters of the edited scenario, sorted by name.
 */
data class CounterSelectionUiState(
    val counters: List<CounterSelectionUiItem>,
)

/** @param counterName the name of the counter, unique in the scenario. */
data class CounterSelectionUiItem(
    val counterName: String,
    val counterStartingValueDesc: String,
)
