package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.scenario.config

import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.common.InfiniteValueUiState

/**
 * State of the [DumbScenarioConfigPage].
 *
 * @param name the name of the dumb scenario.
 * @param isNameInError true if the name is not valid.
 * @param repeat the number of times the dumb scenario is repeated.
 * @param maxDuration the maximum duration of the dumb scenario execution, in minutes.
 * @param randomizeChecked true if the anti-detection is enabled.
 */
internal data class DumbScenarioConfigUiState(
    val name: String,
    val isNameInError: Boolean,
    val repeat: InfiniteValueUiState,
    val maxDuration: InfiniteValueUiState,
    val randomizeChecked: Boolean,
)
