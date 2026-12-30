package com.thesoftmax.aiclicker.feature.tutorial.ui.overlay

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.geometry.Rect

internal sealed interface TutorialSpotlightUiState {

    /** No instructions to display, the whole screen is dimmed. */
    data object Loading : TutorialSpotlightUiState

    /**
     * @property target the element to click to end the step, in screen coordinates. Null if there is none, or if it is
     *                  not displayed.
     * @property isInstructionsInTopHalf true to display the instructions in the top half of the screen, false for the
     *                                   bottom one. Always true when the next button is displayed.
     */
    data class Loaded(
        @field:StringRes val instructionsRes: Int,
        val image: TutorialInstructionsImageUiState?,
        val isNextButtonVisible: Boolean,
        val target: Rect?,
        val isInstructionsInTopHalf: Boolean,
    ) : TutorialSpotlightUiState
}

internal data class TutorialInstructionsImageUiState(
    @field:DrawableRes val imageRes: Int,
    @field:StringRes val descriptionRes: Int,
)
