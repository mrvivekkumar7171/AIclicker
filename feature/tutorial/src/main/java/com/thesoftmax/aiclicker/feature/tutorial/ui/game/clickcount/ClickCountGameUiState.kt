package com.thesoftmax.aiclicker.feature.tutorial.ui.game.clickcount

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType

internal sealed interface ClickCountGameUiState {

    data object Loading : ClickCountGameUiState

    /**
     * @property targets the targets to display, empty while the game is not started.
     * @property isMenuPlaceholderVisible true while the floating menu isn't displayed over its placeholder.
     */
    data class Loaded(
        @field:StringRes val instructionsRes: Int,
        val score: Int,
        val highScore: Int,
        val timeLeft: Long,
        val isGameStarted: Boolean,
        val targets: List<ClickCountGameTargetUiState>,
        val isMenuPlaceholderVisible: Boolean,
        val isCompletionDialogDisplayed: Boolean,
    ) : ClickCountGameUiState
}

/** A target of the game. Its center is at [x], [y], in ratio of the game area size. */
internal sealed interface ClickCountGameTargetUiState {

    val type: QuickClickGameTargetType
    val x: Float
    val y: Float

    data class Image(
        override val type: QuickClickGameTargetType,
        override val x: Float,
        override val y: Float,
        @field:DrawableRes val iconRes: Int,
    ) : ClickCountGameTargetUiState

    data class Label(
        override val type: QuickClickGameTargetType,
        override val x: Float,
        override val y: Float,
        @field:StringRes val textRes: Int,
    ) : ClickCountGameTargetUiState

    data class Number(
        override val type: QuickClickGameTargetType,
        override val x: Float,
        override val y: Float,
        val value: String,
    ) : ClickCountGameTargetUiState
}
