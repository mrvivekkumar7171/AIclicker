package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.state

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.Tutorial
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step.TutorialStep

/**
 * Lifecycle state of the tutorial engine, emitted on [TutorialRepository.tutorialState].
 *
 * Feature UIs observe this flow to show or hide tutorial overlays and react to step transitions.
 */
sealed interface TutorialState {

    /** The engine is idle — no tutorial is running. */
    data object Stopped : TutorialState

    /**
     * A tutorial is currently running.
     *
     * @property tutorial the tutorial definition that was started.
     * @property isCompleted `true` once the user has finished all steps.
     * @property isCurrentStepStarted `true` once the current step's [TutorialStepStartCondition]
     *   has been satisfied and the step is actively shown to the user.
     * @property currentStep the step currently being executed, or `null` briefly during transitions.
     */
    data class Started(
        val tutorial: Tutorial,
        val isCompleted: Boolean,
        val isCurrentStepStarted: Boolean,
        val currentStep: TutorialStep?,
    ) : TutorialState

}

