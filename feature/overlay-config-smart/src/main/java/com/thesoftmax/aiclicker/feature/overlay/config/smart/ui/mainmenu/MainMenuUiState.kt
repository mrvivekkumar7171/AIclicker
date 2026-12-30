package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.mainmenu

/**
 * State of the [MainMenu].
 *
 * @param isDetecting true if the detection is running, false if not.
 * @param isPlayButtonEnabled true if the play/pause button can be clicked.
 * @param isProjectionErrorVisible true if the media projection is not started and the error badge should be shown.
 * @param isDebugPanelVisible true if the live debugging panel should be displayed next to the menu items.
 */
data class MainMenuUiState(
    val isDetecting: Boolean,
    val isPlayButtonEnabled: Boolean,
    val isProjectionErrorVisible: Boolean,
    val isDebugPanelVisible: Boolean,
)
