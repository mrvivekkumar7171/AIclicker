package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step

import androidx.annotation.StringRes


/**
 * A single step in a tutorial's step sequence.
 *
 * Each step has a [stepStartCondition] that gates when the step becomes active and a
 * [stepEndCondition] that determines when the engine advances to the next step. The concrete
 * subtype defines what the UI should render while the step is active.
 */
sealed class TutorialStep {

    /** Condition that must be met before this step is considered started. */
    abstract val stepStartCondition: TutorialStepStartCondition

    /** Condition that must be met to advance to the next step. */
    abstract val stepEndCondition: TutorialStepEndCondition

    /**
     * A step that toggles the visibility of the floating UI overlay.
     *
     * Always ends immediately ([TutorialStepEndCondition.Immediate]) so the engine moves on
     * without waiting for any user action.
     *
     * @property newVisibility `true` to show the overlay, `false` to hide it.
     */
    data class ChangeFloatingUiVisibility(
        val newVisibility: Boolean,
        override val stepStartCondition: TutorialStepStartCondition,
        override val stepEndCondition: TutorialStepEndCondition.OverlayStackVisibilityChanged =
            TutorialStepEndCondition.OverlayStackVisibilityChanged(newVisibility),
    ) : TutorialStep()

    /**
     * A step that displays an instructional overlay to the user.
     *
     * @property contentTextResId string resource for the main instructional text shown in the overlay.
     * @property image optional image shown alongside the text, or `null` if text-only.
     */
    data class TutorialOverlay(
        override val stepStartCondition: TutorialStepStartCondition,
        override val stepEndCondition: TutorialStepEndCondition,
        @field:StringRes val contentTextResId: Int,
        val image: TutorialStepImage? = null,
    ) : TutorialStep()

    /**
     * Terminal state marker set by the engine once all tutorial steps are done.
     *
     * This step is never part of the authored step list and is never displayed by the fullscreen
     * overlay. It exists solely so that observers (e.g. game fragments) can distinguish between a
     * natural completion and a user-triggered skip.
     *
     * @property completed `true` when the user went through every step normally; `false` when the
     *   user triggered "skip all" to bypass the remaining steps.
     */
    data class EndStep(val completed: Boolean) : TutorialStep() {
        override val stepStartCondition: TutorialStepStartCondition = TutorialStepStartCondition.Immediate
        override val stepEndCondition: TutorialStepEndCondition = TutorialStepEndCondition.Immediate
    }
}
