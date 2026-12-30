package com.thesoftmax.aiclicker.core.smart.debugging.data.mapping

import android.util.Log

import com.thesoftmax.aiclicker.core.smart.debugging.ConditionResultMessageKt.screenConditionResult
import com.thesoftmax.aiclicker.core.smart.debugging.ConditionResultMessageKt.triggerConditionResult
import com.thesoftmax.aiclicker.core.smart.debugging.conditionResultMessage
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportConditionResult

import com.thesoftmax.aiclicker.core.smart.debugging.ConditionResultMessage as ProtoConditionResultMessage


internal fun DebugReportConditionResult.toProtobuf(): ProtoConditionResultMessage =
    conditionResultMessage {
        val result = this@toProtobuf

        conditionId = result.conditionId
        isFulfilled = result.isFulFilled
        when (result) {
            is DebugReportConditionResult.ScreenCondition ->
                screenConditionResult = screenConditionResult {
                    durationMs = result.detectionDurationMs
                    confidenceRate = result.confidenceRate
                }

            is DebugReportConditionResult.TriggerCondition ->
                triggerConditionResult = triggerConditionResult {}
        }
    }

internal fun ProtoConditionResultMessage.toDomain(): DebugReportConditionResult? =
    when (conditionTypeCase) {
        ProtoConditionResultMessage.ConditionTypeCase.SCREENCONDITIONRESULT ->
            DebugReportConditionResult.ScreenCondition(
                conditionId = conditionId,
                isFulFilled = isFulfilled,
                detectionDurationMs = screenConditionResult.durationMs,
                confidenceRate = screenConditionResult.confidenceRate,
            )

        ProtoConditionResultMessage.ConditionTypeCase.TRIGGERCONDITIONRESULT ->
            DebugReportConditionResult.TriggerCondition(
                conditionId = conditionId,
                isFulFilled = isFulfilled,
            )

        ProtoConditionResultMessage.ConditionTypeCase.CONDITIONTYPE_NOT_SET,
        null -> {
            Log.e(LOG_TAG, "Can't read DebugReportConditionResult from protobuf, condition type is not set")
            null
        }
    }

private const val LOG_TAG = "DebugReportConditionResultMapping"
