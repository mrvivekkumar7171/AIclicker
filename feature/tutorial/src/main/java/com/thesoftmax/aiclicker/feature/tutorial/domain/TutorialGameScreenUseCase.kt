package com.thesoftmax.aiclicker.feature.tutorial.domain

import android.graphics.Point

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

import javax.inject.Inject

/**
 * Behaviour shared by the tutorial game screens: the floating UI, the step overlay, the floating menu position and the
 * completion dialog, following the screen lifecycle.
 *
 * Holds the state of a single screen, it must not be shared between them.
 */
class TutorialGameScreenUseCase @Inject constructor(
    private val tutorialGame: TutorialGameUseCase,
) {

    private val isCompletionDialogDismissed = MutableStateFlow(false)

    /** Kept while the screen is stopped, to restore the floating UI when it is started again. */
    private var isFloatingUiDisplayed: Boolean = true
    private var isScreenStarted: Boolean = false
    private var menuPosition: Point? = null
    /** Applies the floating UI visibility and the step overlay of the tutorial, while the screen is started. */
    private var tutorialUiJob: Job? = null

    val shouldExit: Flow<Boolean> = tutorialGame.isScenarioStopped

    /** True while the floating menu isn't displayed over its placeholder. */
    val isMenuPlaceholderVisible: Flow<Boolean> = tutorialGame.isFloatingUiSuspended

    val isCompletionDialogDisplayed: Flow<Boolean> =
        combine(tutorialGame.isGameCompleted, isCompletionDialogDismissed) { isCompleted, isDismissed ->
            isCompleted && !isDismissed
        }

    fun dismissCompletionDialog() {
        isCompletionDialogDismissed.value = true
    }

    /** Displays the completion dialog again, once a new game is won. */
    fun onNewGameStarted() {
        isCompletionDialogDismissed.value = false
    }

    /** @param position the position of the floating menu placeholder, in screen coordinates. */
    fun onMenuPlaceholderPositioned(position: Point) {
        if (position == menuPosition) return
        menuPosition = position

        if (isScreenStarted) {
            tutorialGame.unlockMenuPosition()
            tutorialGame.lockMenuPosition(position)
        }
    }

    /** @param scope the scope applying the tutorial UI, until [onScreenStopped]. */
    fun onScreenStarted(scope: CoroutineScope) {
        isScreenStarted = true
        menuPosition?.let(tutorialGame::lockMenuPosition)

        tutorialUiJob = scope.launch {
            launch {
                tutorialGame.isFloatingUiDisplayed
                    .onStart { emit(isFloatingUiDisplayed) }
                    .collect { isDisplayed ->
                        isFloatingUiDisplayed = isDisplayed
                        tutorialGame.setFloatingUiSuspended(!isDisplayed)
                    }
            }
            // Without a new overlay below, the step overlay is kept and only its content changes with the step
            launch {
                combine(
                    tutorialGame.isStepOverlayDisplayed.distinctUntilChanged(),
                    tutorialGame.overlayBelowStepOverlay,
                ) { isDisplayed, _ -> isDisplayed }
                    .collect { isDisplayed ->
                        if (isDisplayed) tutorialGame.redisplayStepOverlay()
                        else tutorialGame.setStepOverlayDisplayed(false)
                    }
            }
        }
    }

    fun onScreenStopped() {
        isScreenStarted = false
        tutorialUiJob?.cancel()
        tutorialUiJob = null

        tutorialGame.stopDetection()
        tutorialGame.setStepOverlayDisplayed(false)
        tutorialGame.setFloatingUiSuspended(true)
        tutorialGame.unlockMenuPosition()
    }
}
