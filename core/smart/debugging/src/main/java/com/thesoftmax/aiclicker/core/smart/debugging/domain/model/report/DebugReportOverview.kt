package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report

import kotlin.time.Duration

/**
 * Overview of the detection session.
 *
 * @param duration The duration of the detection session.
 * @param frameCount The number of frames processed during the session.
 * @param averageFrameProcessingDuration The average duration of a frame processing.
 * @param eventFulfilledCount The number of events that have been fulfilled during the session.
 * @param counterNames The names of all counters available in the scenario that was ran to made this report.
 */
data class DebugReportOverview(
    val scenarioId: Long,
    val duration: Duration,
    val frameCount: Long,
    val averageFrameProcessingDuration: Duration,
    val eventFulfilledCount: Int,
    val counterNames: Set<String>,
)
