package com.thesoftmax.aiclicker.core.smart.debugging.data.mapping

import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportActionResult
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportConditionResult
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportEventOccurrence

import org.junit.Assert.assertEquals
import org.junit.Test

import com.thesoftmax.aiclicker.core.smart.debugging.DebugReportMessage as ProtoDebugReportMessage

class DebugReportEventOccurrenceMappingTests {

    private fun DebugReportEventOccurrence.roundTrip(): DebugReportEventOccurrence? =
        ProtoDebugReportMessage.parseFrom(toProtobuf().toByteArray()).toDomain()

    @Test
    fun event_mixedConditions_roundTrip_keepsOrder() {
        val occurrence = DebugReportEventOccurrence.Event(
            eventId = 7L,
            relativeTimestampMs = 2_000L,
            frameNumber = 18L,
            conditionsResults = listOf(
                DebugReportConditionResult.ScreenCondition(
                    conditionId = 1L,
                    isFulFilled = true,
                    detectionDurationMs = 12L,
                    confidenceRate = 91.0,
                ),
                DebugReportConditionResult.TriggerCondition(conditionId = 2L, isFulFilled = true),
                DebugReportConditionResult.ScreenCondition(
                    conditionId = 3L,
                    isFulFilled = false,
                    detectionDurationMs = 4L,
                    confidenceRate = 10.5,
                ),
            ),
            counterChanges = listOf(
                DebugReportActionResult.CounterChange(counterName = "score", previousValue = 1.0, newValue = 2.0),
            ),
            eventStateChanges = listOf(
                DebugReportActionResult.EventStateChange(eventId = 9L, newValue = false),
            ),
            eventGroupStateChanges = listOf(
                DebugReportActionResult.EventGroupStateChange(groupId = 4L, newValue = true),
            ),
        )

        assertEquals(occurrence, occurrence.roundTrip())
    }

    @Test
    fun event_noConditions_roundTrip() {
        val occurrence = DebugReportEventOccurrence.Event(
            eventId = 7L,
            relativeTimestampMs = 0L,
            frameNumber = 1L,
            conditionsResults = emptyList(),
            counterChanges = emptyList(),
            eventStateChanges = emptyList(),
            eventGroupStateChanges = emptyList(),
        )

        assertEquals(occurrence, occurrence.roundTrip())
    }
}
