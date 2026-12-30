package com.thesoftmax.aiclicker.feature.overlay.debugging

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventExecutionFlow
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportActionResult
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportConditionResult
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportEventOccurrence
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportHoldReleaseReason

internal fun testEvent(
    id: Long,
    name: String = "Event $id",
    conditions: List<Condition> = emptyList(),
    actions: List<Action> = emptyList(),
    priority: Int = 0,
): Event = Event(
    id = Identifier(id = id),
    groupId = Identifier(id = 1L),
    name = name,
    enabledOnStart = true,
    actions = actions,
    conditions = conditions,
    executionFlow = EventExecutionFlow.BREAK_FRAME,
    cooldownMs = 0,
    priority = priority,
)

internal fun testEventOccurrence(
    eventId: Long,
    relativeTimestampMs: Long = 0L,
    frameNumber: Long = 1L,
    conditionsResults: List<DebugReportConditionResult> = emptyList(),
    counterChanges: List<DebugReportActionResult.CounterChange> = emptyList(),
    eventStateChanges: List<DebugReportActionResult.EventStateChange> = emptyList(),
    eventGroupStateChanges: List<DebugReportActionResult.EventGroupStateChange> = emptyList(),
): DebugReportEventOccurrence.Event = DebugReportEventOccurrence.Event(
    eventId = eventId,
    relativeTimestampMs = relativeTimestampMs,
    frameNumber = frameNumber,
    conditionsResults = conditionsResults,
    counterChanges = counterChanges,
    eventStateChanges = eventStateChanges,
    eventGroupStateChanges = eventGroupStateChanges,
)

internal fun testHeldEventCheck(
    eventId: Long,
    relativeTimestampMs: Long = 0L,
    frameNumber: Long = 1L,
    conditionsResults: List<DebugReportConditionResult> = emptyList(),
    releaseReason: DebugReportHoldReleaseReason? = null,
    holdDurationMs: Long = 100L,
): DebugReportEventOccurrence.HeldEventCheck = DebugReportEventOccurrence.HeldEventCheck(
    eventId = eventId,
    relativeTimestampMs = relativeTimestampMs,
    frameNumber = frameNumber,
    conditionsResults = conditionsResults,
    releaseReason = releaseReason,
    holdDurationMs = holdDurationMs,
)
