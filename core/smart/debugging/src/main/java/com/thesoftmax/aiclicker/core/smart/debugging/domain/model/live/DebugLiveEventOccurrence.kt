package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.live

import com.thesoftmax.aiclicker.core.domain.model.event.Event

/**
 * Event occurrence during a live debugging session.
 *
 * @param conditionsResults the results of the conditions verified for this occurrence, in verification order.
 */
data class DebugLiveEventOccurrence(
    val event: Event,
    val fulfilled: Boolean,
    val fulfilledCount: Int,
    val processingDurationMs: Long,
    val timestamp: Long,
    val conditionsResults: List<DebugLiveEventConditionResult>,
)
