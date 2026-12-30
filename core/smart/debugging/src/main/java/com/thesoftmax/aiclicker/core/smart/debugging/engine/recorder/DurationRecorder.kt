package com.thesoftmax.aiclicker.core.smart.debugging.engine.recorder

internal class DurationRecorder {

    var startTimestampMs: Long = 0L
        private set

    /** Start the duration measuring with now as start time. */
    fun start() {
        startTimestampMs = System.currentTimeMillis()
    }

    /** Duration in milliseconds since [start] call. */
    fun durationMs(): Long =
        if (startTimestampMs == 0L) 0 else System.currentTimeMillis() - startTimestampMs

    /** Reset the duration measuring. [startTimestampMs] & [durationMs] will be set to 0. */
    fun reset() {
        startTimestampMs = 0
    }
}