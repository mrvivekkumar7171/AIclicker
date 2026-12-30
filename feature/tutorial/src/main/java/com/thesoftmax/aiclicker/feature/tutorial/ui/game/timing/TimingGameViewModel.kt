package com.thesoftmax.aiclicker.feature.tutorial.ui.game.timing

import android.graphics.Point

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialSubjectController
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.state.TutorialSubjectState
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

/** ViewModel for the [TimingGameScreen]. */
@HiltViewModel
internal class TimingGameViewModel @Inject constructor(
    private val tutorialGame: TutorialGameUseCase,
    private val gameScreen: TutorialGameScreenUseCase,
) : ViewModel() {

    private val gameState: Flow<TutorialSubjectState.TimingGame> = tutorialGame.subjectState
        .filterIsInstance<TutorialSubjectState.TimingGame>()

    val shouldExit: StateFlow<Boolean> = gameScreen.shouldExit
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(3_000), false)

    val uiState: StateFlow<TimingGameUiState> = combine(
        gameState,
        gameScreen.isCompletionDialogDisplayed,
        gameScreen.isMenuPlaceholderVisible,
    ) { game, isCompletionDialogDisplayed, isMenuPlaceholderVisible ->
        game.toUiState(
            isMenuPlaceholderVisible = isMenuPlaceholderVisible,
            isCompletionDialogDisplayed = isCompletionDialogDisplayed,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(3_000), TimingGameUiState.Loading)

    /** Starts the game on the first hit, then gives the hits to the game. */
    fun onTimingButtonHit() {
        val controller = getGameController() ?: return
        val isStarted = (controller.state.value as? TutorialSubjectState.TimingGame)?.isStarted == true

        if (isStarted) {
            controller.onGameTimingButtonHit()
        } else {
            gameScreen.onNewGameStarted()
            controller.start()
        }
    }

    fun resetGame() {
        getGameController()?.stop()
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

    private fun getGameController(): TutorialSubjectController.TimingGame? =
        tutorialGame.getSubjectController() as? TutorialSubjectController.TimingGame
}

private fun TutorialSubjectState.TimingGame.toUiState(
    isMenuPlaceholderVisible: Boolean,
    isCompletionDialogDisplayed: Boolean,
): TimingGameUiState.Loaded =
    TimingGameUiState.Loaded(
        instructionsRes = subject.instructionsResId,
        clickCount = clickCount,
        targetClickCount = subject.clickCount,
        targetTotalDiffMs = subject.targetTotalDiffMs,
        cumulativeTimeDiffMs = cumulativeTimeDiffMs.toSignedString(),
        lastTimeDiffMs = lastTimeDiffMs.toSignedString(),
        isTimingButtonEnabled = isWon == null,
        isMenuPlaceholderVisible = isMenuPlaceholderVisible,
        isCompletionDialogDisplayed = isCompletionDialogDisplayed,
    )

private fun Long.toSignedString(): String =
    if (this >= 0) "+$this" else "$this"
