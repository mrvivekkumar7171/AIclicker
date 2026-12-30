package com.thesoftmax.aiclicker.core.common.tutorial.domain

import android.content.Intent
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.Tutorial
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.Tip
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.state.TutorialState

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow


/**
 * Entry point for the tutorial engine, exposed to feature modules.
 *
 * Provides read access to the current tutorial execution state. Starting and stopping tutorials
 * is handled internally by the engine; consumers observe [tutorialState] to react to transitions.
 */
interface TutorialRepository {

    val tutorialsCompletionState: Flow<Map<String, Boolean>>

    val tutorialSubjectController: StateFlow<TutorialSubjectController?>

    /** Current state of the tutorial engine. Emits [TutorialState.Stopped] when idle. */
    val tutorialState: StateFlow<TutorialState>


    /**
     * Starts a new tutorial.
     *
     * @param tutorial the tutorial to be loaded.
     * @param mpResultCode the result code of the MediaProjection request
     * @param mpData the intent data of the MediaProjection request
     */
    fun startTutorial(tutorial: Tutorial, mpResultCode: Int, mpData: Intent)

    fun stopTutorial()

    fun isTutorialStarted(): Boolean

    fun nextTutorialStep()
    fun skipToLastTutorialStep()

    fun shouldShowTip(tip: Tip): Flow<Boolean>
    fun dontShowTipAgain(tip: Tip)

}