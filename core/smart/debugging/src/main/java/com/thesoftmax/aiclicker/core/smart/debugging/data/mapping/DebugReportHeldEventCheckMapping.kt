package com.thesoftmax.aiclicker.core.smart.debugging.data.mapping

import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportEventOccurrence
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportHoldReleaseReason
import com.thesoftmax.aiclicker.core.smart.debugging.heldEventCheckMessage

import com.thesoftmax.aiclicker.core.smart.debugging.HeldEventCheckMessage as ProtoHeldEventCheckMessage


internal fun DebugReportEventOccurrence.HeldEventCheck.toHeldEventCheckProtobuf(): ProtoHeldEventCheckMessage =
    heldEventCheckMessage {
        val check = this@toHeldEventCheckProtobuf

        eventId = check.eventId
        holdState = check.releaseReason.toProtoHoldState()
        holdDurationMs = check.holdDurationMs
        frameNumber = check.frameNumber
        conditionResults.addAll(check.conditionsResults.map { result -> result.toProtobuf() })
    }

internal fun ProtoHeldEventCheckMessage.toDomain(relativeTimestamp: Long): DebugReportEventOccurrence.HeldEventCheck? {
    val releaseReason = when (holdState) {
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_HELD -> null
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_UNFULFILLED -> DebugReportHoldReleaseReason.UNFULFILLED
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_ACTIONS_COMPLETED -> DebugReportHoldReleaseReason.ACTIONS_COMPLETED
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_DURATION_ELAPSED -> DebugReportHoldReleaseReason.DURATION_ELAPSED
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_INTERRUPTED -> DebugReportHoldReleaseReason.INTERRUPTED
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_EVENT_DISABLED -> DebugReportHoldReleaseReason.EVENT_DISABLED
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_OTHER_EVENT -> DebugReportHoldReleaseReason.OTHER_EVENT
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_SCREEN_ROTATION -> DebugReportHoldReleaseReason.SCREEN_ROTATION
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_SCENARIO_STOPPED -> DebugReportHoldReleaseReason.SCENARIO_STOPPED
        ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_UNSPECIFIED,
        ProtoHeldEventCheckMessage.HoldState.UNRECOGNIZED -> return null
    }

    return DebugReportEventOccurrence.HeldEventCheck(
        eventId = eventId,
        relativeTimestampMs = relativeTimestamp,
        frameNumber = frameNumber,
        conditionsResults = conditionResultsList.mapNotNull { result -> result.toDomain() },
        releaseReason = releaseReason,
        holdDurationMs = holdDurationMs,
    )
}

private fun DebugReportHoldReleaseReason?.toProtoHoldState(): ProtoHeldEventCheckMessage.HoldState =
    when (this) {
        null -> ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_HELD
        DebugReportHoldReleaseReason.UNFULFILLED -> ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_UNFULFILLED
        DebugReportHoldReleaseReason.ACTIONS_COMPLETED -> ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_ACTIONS_COMPLETED
        DebugReportHoldReleaseReason.DURATION_ELAPSED -> ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_DURATION_ELAPSED
        DebugReportHoldReleaseReason.INTERRUPTED -> ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_INTERRUPTED
        DebugReportHoldReleaseReason.EVENT_DISABLED -> ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_EVENT_DISABLED
        DebugReportHoldReleaseReason.OTHER_EVENT -> ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_OTHER_EVENT
        DebugReportHoldReleaseReason.SCREEN_ROTATION -> ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_SCREEN_ROTATION
        DebugReportHoldReleaseReason.SCENARIO_STOPPED -> ProtoHeldEventCheckMessage.HoldState.HOLD_STATE_RELEASED_SCENARIO_STOPPED
    }
