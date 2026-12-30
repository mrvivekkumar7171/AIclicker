package com.thesoftmax.aiclicker.core.smart.debugging.engine.recorder

import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportActionResult
import javax.inject.Inject

internal class EventStateRecorder @Inject constructor() {

    private val _changes: MutableList<DebugReportActionResult.EventStateChange> = mutableListOf()
    val changes: List<DebugReportActionResult.EventStateChange> = _changes

    private val _groupChanges: MutableList<DebugReportActionResult.EventGroupStateChange> = mutableListOf()
    val groupChanges: List<DebugReportActionResult.EventGroupStateChange> = _groupChanges

    fun onEventProcessingStarted() {
        _changes.clear()
        _groupChanges.clear()
    }

    fun onEventStateChanged(event: Event, newValue: Boolean) {
        _changes.add(
            DebugReportActionResult.EventStateChange(
                eventId = event.id.databaseId,
                newValue = newValue,
            )
        )
    }

    fun onEventGroupStateChanged(group: EventGroup, newValue: Boolean) {
        _groupChanges.add(
            DebugReportActionResult.EventGroupStateChange(
                groupId = group.id.databaseId,
                newValue = newValue,
            )
        )
    }

    fun reset() {
        _changes.clear()
        _groupChanges.clear()
    }
}