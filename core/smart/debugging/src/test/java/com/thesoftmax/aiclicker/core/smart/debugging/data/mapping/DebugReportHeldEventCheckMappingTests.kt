package com.thesoftmax.aiclicker.core.smart.debugging.data.mapping

import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportConditionResult
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportEventOccurrence
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportHoldReleaseReason
import com.thesoftmax.aiclicker.core.smart.debugging.heldEventCheckMessage

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

import com.thesoftmax.aiclicker.core.smart.debugging.DebugReportMessage as ProtoDebugReportMessage

class DebugReportHeldEventCheckMappingTests {

    private fun DebugReportEventOccurrence.roundTrip(): DebugReportEventOccurrence? =
        ProtoDebugReportMessage.parseFrom(toProtobuf().toByteArray()).toDomain()

    private fun heldEventCheck(
        conditionsResults: List<DebugReportConditionResult> = emptyList(),
        releaseReason: DebugReportHoldReleaseReason? = null,
    ) = DebugReportEventOccurrence.HeldEventCheck(
        eventId = 12L,
        relativeTimestampMs = 4_500L,
        frameNumber = 42L,
        conditionsResults = conditionsResults,
        releaseReason = releaseReason,
        holdDurationMs = 1_250L,
    )

    @Test
    fun held_roundTrip() {
        val occurrence = heldEventCheck(
            conditionsResults = listOf(
                DebugReportConditionResult.ScreenCondition(
                    conditionId = 3L,
                    isFulFilled = true,
                    detectionDurationMs = 7L,
                    confidenceRate = 98.5,
                ),
            ),
        )

        assertEquals(occurrence, occurrence.roundTrip())
    }

    @Test
    fun released_roundTrip() {
        val occurrence = heldEventCheck(
            conditionsResults = listOf(
                DebugReportConditionResult.ScreenCondition(
                    conditionId = 3L,
                    isFulFilled = false,
                    detectionDurationMs = 7L,
                    confidenceRate = 12.0,
                ),
            ),
            releaseReason = DebugReportHoldReleaseReason.UNFULFILLED,
        )

        assertEquals(occurrence, occurrence.roundTrip())
    }

    @Test
    fun mixedConditions_roundTrip_keepsOrder() {
        val occurrence = heldEventCheck(
            conditionsResults = listOf(
                DebugReportConditionResult.TriggerCondition(conditionId = 5L, isFulFilled = true),
                DebugReportConditionResult.ScreenCondition(
                    conditionId = 3L,
                    isFulFilled = true,
                    detectionDurationMs = 7L,
                    confidenceRate = 98.5,
                ),
                DebugReportConditionResult.TriggerCondition(conditionId = 6L, isFulFilled = false),
            ),
            releaseReason = DebugReportHoldReleaseReason.UNFULFILLED,
        )

        assertEquals(occurrence, occurrence.roundTrip())
    }

    @Test
    fun allReleaseReasons_roundTrip() {
        DebugReportHoldReleaseReason.entries.forEach { reason ->
            val occurrence = heldEventCheck(releaseReason = reason)
            assertEquals(occurrence, occurrence.roundTrip())
        }
    }

    @Test
    fun heldEventCheck_hasNoActionsResults() {
        val occurrence = heldEventCheck()

        assertEquals(emptyList<Any>(), occurrence.counterChanges)
        assertEquals(emptyList<Any>(), occurrence.eventStateChanges)
    }

    @Test
    fun unspecifiedHoldState_isIgnored() {
        val message = heldEventCheckMessage {
            eventId = 1L
        }

        assertNull(message.toDomain(0L))
    }
}
