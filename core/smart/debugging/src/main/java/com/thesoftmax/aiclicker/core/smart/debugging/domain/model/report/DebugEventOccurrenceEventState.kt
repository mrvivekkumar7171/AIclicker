package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report

/**
 * The state of a event after an event occurrence.
 *
 * @param eventId the unique identifier of the event.
 * @param eventName the name of the event.
 * @param currentValue the event state after the execution of the event occurrence.
 * @param previousValue the event state before the execution of the event occurrence. Null if the value was not changed by
 * this event occurrence.
 */
data class DebugEventOccurrenceEventState(
    val eventId: Long,
    val eventName: String,
    val currentValue: Boolean,
    val previousValue: Boolean? = null,
)
