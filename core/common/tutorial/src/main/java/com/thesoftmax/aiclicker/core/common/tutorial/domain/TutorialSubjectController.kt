package com.thesoftmax.aiclicker.core.common.tutorial.domain

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.TutorialSubject
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.state.TutorialSubjectState
import kotlinx.coroutines.flow.StateFlow


/**
 * Runtime controller for the active tutorial subject, returned by the engine when a tutorial starts.
 *
 * The feature layer uses this handle to drive the subject-specific logic (e.g. starting a game,
 * reporting hits) and to observe its live state. The sealed hierarchy mirrors [TutorialSubject]:
 * each subject type has a matching controller sub-interface.
 */
sealed interface TutorialSubjectController {

    /** Live game state: score, time left, target positions, and finish/win flags. */
    val state: StateFlow<TutorialSubjectState>

    /** Starts the subject. */
    fun start()

    /** Stops the subject and releases any ongoing work (coroutines, timers). */
    fun stop()


    /** Controller for a [TutorialSubject.QuickClickGame] subject. */
    interface QuickClickGame : TutorialSubjectController {

        /**
         * Notifies the controller that the user tapped a valid target.
         *
         * @param target the type of target that was hit.
         */
        fun onGameTargetHit(target: QuickClickGameTargetType)
    }

    /** Controller for a [TutorialSubject.TimingGame] subject. */
    interface TimingGame : TutorialSubjectController {

        /**
         * Notifies the controller that the user tapped the timing button
         */
        fun onGameTimingButtonHit()
    }
}