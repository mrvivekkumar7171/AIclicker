package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.config

/**
 * State of the [CountersConfigDialog].
 *
 * @param counters the counters of the edited scenario, sorted by name.
 * @param isReplacing true while the user is selecting the counter replacing the one selected for deletion. The other
 * interactions are disabled until the replacement is selected or cancelled.
 */
data class CountersConfigUiState(
    val counters: List<CounterUiItem>,
    val isReplacing: Boolean,
)

/**
 * A counter of the [CountersConfigDialog].
 *
 * @param name the name of the counter, unique in the scenario.
 * @param isReferenced true if at least one action or condition uses this counter. It can only be deleted by replacing
 * it with another counter.
 * @param isSelectedForReplacement true if this counter will be deleted once its replacement is selected.
 */
data class CounterUiItem(
    val name: String,
    val description: String,
    val isExpanded: Boolean,
    val startingValue: String,
    val writtenByText: String,
    val writtenByEnabled: Boolean,
    val readByText: String,
    val readByEnabled: Boolean,
    val deleteText: String,
    val deleteEnabled: Boolean,
    val isReferenced: Boolean,
    val isSelectedForReplacement: Boolean,
)
