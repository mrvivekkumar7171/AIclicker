package com.thesoftmax.aiclicker.core.smart.debugging.engine.recorder

import com.thesoftmax.aiclicker.core.domain.model.event.Event
import javax.inject.Inject

/**
 * Records the hold of a pointer by an event.
 *
 * The debug engine handles the processing callbacks asynchronously, so all timestamps are provided by the caller and
 * captured when the callback is received, not when it is handled.
 */
internal class HeldEventRecorder @Inject constructor() {

    /** The event currently holding a pointer, if any. */
    var heldEvent: Event? = null
        private set

    /** The timestamp of the start of the current hold, in milliseconds. 0 if nothing is held. */
    var holdStartTimestampMs: Long = 0L
        private set

    fun onHeldEventChanged(event: Event?, timestampMs: Long) {
        heldEvent = event
        holdStartTimestampMs = if (event != null) timestampMs else 0L
    }

    /** @return the duration of the hold of [event] at [timestampMs], or 0 if [event] is not the held one. */
    fun getHoldDurationMs(event: Event, timestampMs: Long): Long =
        if (heldEvent?.id != event.id) 0L
        else (timestampMs - holdStartTimestampMs).coerceAtLeast(0L)

    fun reset() {
        heldEvent = null
        holdStartTimestampMs = 0L
    }
}
