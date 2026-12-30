package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.scenario

/**
 * State of the [DumbScenarioDialog].
 *
 * @param pagesInError the pages with a field not correctly configured, displayed with an error badge.
 * @param canBeSaved true if the edited dumb scenario is valid and can be saved in database.
 */
internal data class DumbScenarioDialogUiState(
    val pagesInError: Set<DumbScenarioPage>,
    val canBeSaved: Boolean,
)
