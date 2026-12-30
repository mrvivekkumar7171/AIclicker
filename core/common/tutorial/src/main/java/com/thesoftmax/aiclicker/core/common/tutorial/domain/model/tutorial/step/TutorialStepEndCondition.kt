package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.monitoring.MonitoredViewType

/**
 * Condition that must be satisfied to advance past the current [TutorialStep].
 *
 * The engine monitors the relevant signal and moves to the next step once the condition is met.
 */
sealed class TutorialStepEndCondition {

    /** Step ends immediately after it starts — the engine advances without any user action. */
    data object Immediate : TutorialStepEndCondition()

    /** Step ends once the overlay backstack visibility has changed. */
    data class OverlayStackVisibilityChanged(val newVisibility: Boolean) : TutorialStepEndCondition()

    /**
     * Step ends when the user explicitly taps the "Next" button in the tutorial overlay.
     *
     * The engine exposes `onNextStepButtonPressed()` for the feature layer to call on that tap.
     */
    data object NextButton : TutorialStepEndCondition()

    /**
     * Step ends when the specified monitored UI element is clicked.
     *
     * @property type the UI element whose click event triggers advancement to the next step.
     */
    data class MonitoredViewClicked(val type: MonitoredViewType) : TutorialStepEndCondition()
}