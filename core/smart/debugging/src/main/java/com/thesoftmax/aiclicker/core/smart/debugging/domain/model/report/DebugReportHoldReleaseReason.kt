package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report

/** The reason of the release of a pointer held by an event. */
enum class DebugReportHoldReleaseReason {
    /** The conditions of the held event are no longer fulfilled. */
    UNFULFILLED,
    /** All the actions of the held event have been executed. */
    ACTIONS_COMPLETED,
    /** The defined hold duration has elapsed. */
    DURATION_ELAPSED,
    /** The pointer has been lifted outside of the scenario, most likely by a user interaction with the screen. */
    INTERRUPTED,
    /** The held event has been disabled. */
    EVENT_DISABLED,
    /** The gesture of another event has taken over or ended the hold. */
    OTHER_EVENT,
    /** The screen orientation has changed. */
    SCREEN_ROTATION,
    /** The scenario has been stopped. */
    SCENARIO_STOPPED,
}
