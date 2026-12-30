package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.mainmenu

/**
 * State of the [DumbMainMenu].
 *
 * @param isPlaying true if the dumb scenario is running, false if not.
 * @param isPlayButtonEnabled true if the play/pause button can be clicked.
 */
internal data class DumbMainMenuUiState(
    val isPlaying: Boolean,
    val isPlayButtonEnabled: Boolean,
)
