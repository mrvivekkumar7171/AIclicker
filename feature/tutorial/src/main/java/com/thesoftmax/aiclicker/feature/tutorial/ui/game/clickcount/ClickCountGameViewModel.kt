package com.thesoftmax.aiclicker.feature.tutorial.ui.game.clickcount

import android.graphics.Point

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialSubjectController
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.state.TutorialSubjectState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType
import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.TutorialGameScreenUseCase
import com.thesoftmax.aiclicker.feature.tutorial.domain.TutorialGameUseCase

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [ClickCountGameScreen]. */
@HiltViewModel
internal class ClickCountGameViewModel @Inject constructor(
    private val tutorialGame: TutorialGameUseCase,
    private val gameScreen: TutorialGameScreenUseCase,
) : ViewModel() {

    private val gameState: Flow<TutorialSubjectState.QuickClickGame> = tutorialGame.subjectState
        .filterIsInstance<TutorialSubjectState.QuickClickGame>()

    val shouldExit: StateFlow<Boolean> = gameScreen.shouldExit
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(3_000), false)

    val uiState: StateFlow<ClickCountGameUiState> = combine(
        gameState,
        gameScreen.isCompletionDialogDisplayed,
        gameScreen.isMenuPlaceholderVisible,
    ) { game, isCompletionDialogDisplayed, isMenuPlaceholderVisible ->
        game.toUiState(
            isMenuPlaceholderVisible = isMenuPlaceholderVisible,
            isCompletionDialogDisplayed = isCompletionDialogDisplayed,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(3_000), ClickCountGameUiState.Loading)

    fun startGame() {
        gameScreen.onNewGameStarted()
        getGameController()?.start()
    }

    fun onTargetHit(type: QuickClickGameTargetType) {
        getGameController()?.onGameTargetHit(type)
    }

    fun dismissCompletionDialog() {
        gameScreen.dismissCompletionDialog()
    }

    /** @param position the position of the floating menu placeholder, in screen coordinates. */
    fun onMenuPlaceholderPositioned(position: Point) {
        gameScreen.onMenuPlaceholderPositioned(position)
    }

    fun onScreenStarted() {
        gameScreen.onScreenStarted(viewModelScope)
    }

    fun onScreenStopped() {
        gameScreen.onScreenStopped()
    }

    override fun onCleared() {
        tutorialGame.stopTutorial()
    }

    private fun getGameController(): TutorialSubjectController.QuickClickGame? =
        tutorialGame.getSubjectController() as? TutorialSubjectController.QuickClickGame
}

private fun TutorialSubjectState.QuickClickGame.toUiState(
    isMenuPlaceholderVisible: Boolean,
    isCompletionDialogDisplayed: Boolean,
): ClickCountGameUiState.Loaded {
    val isGameStarted = !isFinished && timeLeft > 0

    return ClickCountGameUiState.Loaded(
        instructionsRes = subject.instructionsResId,
        score = score,
        highScore = subject.scoreToReach,
        timeLeft = timeLeft,
        isGameStarted = isGameStarted,
        targets = if (isGameStarted) targets.map { (type, state) -> state.toUiState(type) } else emptyList(),
        isMenuPlaceholderVisible = isMenuPlaceholderVisible,
        isCompletionDialogDisplayed = isCompletionDialogDisplayed,
    )
}

private fun QuickClickGameTargetState.toUiState(type: QuickClickGameTargetType): ClickCountGameTargetUiState {
    val x = position.x
    val y = position.y

    return when (type) {
        QuickClickGameTargetType.IMAGE_BLUE -> ClickCountGameTargetUiState.Image(type, x, y, R.drawable.ic_target_blue)
        QuickClickGameTargetType.IMAGE_RED -> ClickCountGameTargetUiState.Image(type, x, y, R.drawable.ic_target_red)
        QuickClickGameTargetType.IMAGE_GREEN -> ClickCountGameTargetUiState.Image(type, x, y, R.drawable.ic_target_green)
        QuickClickGameTargetType.IMAGE_YELLOW -> ClickCountGameTargetUiState.Image(type, x, y, R.drawable.ic_target_yellow)
        QuickClickGameTargetType.TEXT_DAY -> ClickCountGameTargetUiState.Label(type, x, y, R.string.button_text_day)
        QuickClickGameTargetType.TEXT_GOODBYE -> ClickCountGameTargetUiState.Label(type, x, y, R.string.button_text_goodbye)
        QuickClickGameTargetType.TEXT_HELLO -> ClickCountGameTargetUiState.Label(type, x, y, R.string.button_text_hello)
        QuickClickGameTargetType.TEXT_NIGHT -> ClickCountGameTargetUiState.Label(type, x, y, R.string.button_text_night)
        QuickClickGameTargetType.NUMBER -> ClickCountGameTargetUiState.Number(
            type = type,
            x = x,
            y = y,
            value = (this as? QuickClickGameTargetState.ChangingContent)?.content?.toString().orEmpty(),
        )
    }
}
