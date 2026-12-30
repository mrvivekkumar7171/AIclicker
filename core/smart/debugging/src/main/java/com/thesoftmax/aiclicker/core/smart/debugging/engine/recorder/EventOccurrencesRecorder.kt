package com.thesoftmax.aiclicker.core.smart.debugging.engine.recorder

import com.thesoftmax.aiclicker.core.domain.model.event.Event
import javax.inject.Inject

internal class EventOccurrencesRecorder @Inject constructor() {

    private val eventDurationRecorder: DurationRecorder = DurationRecorder()
    private val eventOccurrences: MutableMap<Long, Int> = mutableMapOf()
    private var lastEventDurationMs: Long = 0

    fun onEventProcessingStarted() {
        eventDurationRecorder.start()
    }

    fun onEventFulfilled(event: Event) {
        eventOccurrences[event.id.databaseId] = (eventOccurrences[event.id.databaseId] ?: 0) + 1
        lastEventDurationMs = eventDurationRecorder.durationMs()
    }

    fun reset() {
        lastEventDurationMs = 0L
        eventOccurrences.clear()
        eventDurationRecorder.reset()
    }

    fun getEventOccurrences(id: Long): Int = eventOccurrences[id] ?: 0
    fun getLastEventDurationMs(): Long = lastEventDurationMs
}