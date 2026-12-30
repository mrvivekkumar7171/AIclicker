package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report

/**
 * The state of a counter after an event occurrence.
 *
 * @param counterName the name of the counter.
 * @param currentValue the value after the execution of the event occurrence.
 * @param previousValue the value before the execution of the event occurrence. Null if the value was not changed by
 * this event occurrence.
 */
data class DebugEventOccurrenceCounterState(
    val counterName: String,
    val currentValue: Double,
    val previousValue: Double? = null,
)