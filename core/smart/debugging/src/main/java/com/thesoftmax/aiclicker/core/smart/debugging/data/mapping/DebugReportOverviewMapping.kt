package com.thesoftmax.aiclicker.core.smart.debugging.data.mapping

import com.thesoftmax.aiclicker.core.smart.debugging.data.DEBUG_REPORT_VERSION
import com.thesoftmax.aiclicker.core.smart.debugging.debugReportOverview
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportOverview
import kotlin.time.Duration.Companion.milliseconds

import com.thesoftmax.aiclicker.core.smart.debugging.DebugReportOverview as ProtoDebugReportOverview


internal fun DebugReportOverview.toProtobuf(): ProtoDebugReportOverview =
    debugReportOverview {
        scenarioId = this@toProtobuf.scenarioId
        durationMs = this@toProtobuf.duration.inWholeMilliseconds
        frameCount = this@toProtobuf.frameCount
        averageFrameProcessingDurationMs = this@toProtobuf.averageFrameProcessingDuration.inWholeMilliseconds
        eventFulfilledCount = this@toProtobuf.eventFulfilledCount
        countersName.addAll(this@toProtobuf.counterNames)
        reportVersion = DEBUG_REPORT_VERSION
    }

internal fun ProtoDebugReportOverview.toDomain(): DebugReportOverview =
    DebugReportOverview(
        scenarioId = scenarioId,
        duration = durationMs.milliseconds,
        frameCount = frameCount,
        averageFrameProcessingDuration = averageFrameProcessingDurationMs.milliseconds,
        eventFulfilledCount = eventFulfilledCount,
        counterNames = countersNameList.toSet(),
    )