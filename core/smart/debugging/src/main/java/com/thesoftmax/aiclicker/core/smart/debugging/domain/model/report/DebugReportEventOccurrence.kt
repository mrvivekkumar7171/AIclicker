package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report

/** Base class for the occurrence of an event during a session with debug report enabled. */
sealed class DebugReportEventOccurrence {

    /** The unique identifier of the Event that has occurred. */
    abstract val eventId: Long
    /** Time since session start at which this event has occurred in milliseconds. */
    abstract val relativeTimestampMs: Long
    /** The number of the frame in the current detection session. */
    abstract val frameNumber: Long
    /** The results for all conditions interpreted for this event occurrence, in verification order. */
    abstract val conditionsResults: List<DebugReportConditionResult>
    /** The list of value changes for the counters. Empty if none have changed. */
    abstract val counterChanges: List<DebugReportActionResult.CounterChange>
    /** The list of event state changes for this occurrence. Empty if none have changed. */
    abstract val eventStateChanges: List<DebugReportActionResult.EventStateChange>
    /** The list of event group state changes for this occurrence. Empty if none have changed. */
    abstract val eventGroupStateChanges: List<DebugReportActionResult.EventGroupStateChange>

    /** An Event has been fulfilled and its actions have been executed. */
    data class Event(
        override val eventId: Long,
        override val relativeTimestampMs: Long,
        override val frameNumber: Long,
        override val conditionsResults: List<DebugReportConditionResult>,
        override val counterChanges: List<DebugReportActionResult.CounterChange>,
        override val eventStateChanges: List<DebugReportActionResult.EventStateChange>,
        override val eventGroupStateChanges: List<DebugReportActionResult.EventGroupStateChange>,
    ) : DebugReportEventOccurrence()

    /**
     * The conditions of an event holding a pointer on the screen have been verified.
     * No actions are executed by this check, so there is never any counter, event or event group state changes.
     *
     * @param releaseReason the reason of the release of the pointer, or null if it is kept held.
     * @param holdDurationMs the duration since the pointer is held, in milliseconds.
     */
    data class HeldEventCheck(
        override val eventId: Long,
        override val relativeTimestampMs: Long,
        override val frameNumber: Long,
        override val conditionsResults: List<DebugReportConditionResult>,
        val releaseReason: DebugReportHoldReleaseReason?,
        val holdDurationMs: Long,
    ) : DebugReportEventOccurrence() {

        /** True if the conditions are still fulfilled and the pointer is kept held, false if it is released. */
        val isHeld: Boolean
            get() = releaseReason == null

        override val counterChanges: List<DebugReportActionResult.CounterChange>
            get() = emptyList()
        override val eventStateChanges: List<DebugReportActionResult.EventStateChange>
            get() = emptyList()
        override val eventGroupStateChanges: List<DebugReportActionResult.EventGroupStateChange>
            get() = emptyList()
    }
}
