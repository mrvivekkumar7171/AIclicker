package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.live

import com.thesoftmax.aiclicker.core.domain.model.event.Event

/**
 * Event holding a pointer on the screen during a live debugging session.
 *
 * @param event the event holding the pointer.
 * @param holdDurationS the duration since the pointer is held, in seconds.
 */
data class DebugLiveHeldEvent(
    val event: Event,
    val holdDurationS: Long,
)
