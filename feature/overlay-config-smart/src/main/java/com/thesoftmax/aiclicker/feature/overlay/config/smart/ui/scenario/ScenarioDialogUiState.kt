package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario

/**
 * State of the [ScenarioDialog].
 *
 * @param pagesInError the pages with a field not correctly configured, displayed with an error badge.
 * @param canBeSaved true if the edited scenario is valid and can be saved in database.
 */
data class ScenarioDialogUiState(
    val pagesInError: Set<ScenarioPage>,
    val canBeSaved: Boolean,
)
