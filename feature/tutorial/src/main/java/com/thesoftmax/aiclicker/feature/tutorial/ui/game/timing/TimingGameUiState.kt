package com.thesoftmax.aiclicker.feature.tutorial.ui.game.timing

import androidx.annotation.StringRes

internal sealed interface TimingGameUiState {

    data object Loading : TimingGameUiState

    /**
     * @property cumulativeTimeDiffMs the signed sum of the time differences, in milliseconds.
     * @property lastTimeDiffMs the signed time difference of the last click, in milliseconds.
     * @property isTimingButtonEnabled false once the game is over, until it is reset.
     * @property isMenuPlaceholderVisible true while the floating menu isn't displayed over its placeholder.
     */
    data class Loaded(
        @field:StringRes val instructionsRes: Int,
        val clickCount: Int,
        val targetClickCount: Int,
        val targetTotalDiffMs: Long,
        val cumulativeTimeDiffMs: String,
        val lastTimeDiffMs: String,
        val isTimingButtonEnabled: Boolean,
        val isMenuPlaceholderVisible: Boolean,
        val isCompletionDialogDisplayed: Boolean,
    ) : TimingGameUiState
}
