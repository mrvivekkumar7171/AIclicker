package com.thesoftmax.aiclicker.core.smart.debugging.engine.recorder

import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import javax.inject.Inject

internal class DebugReportOverviewRecorder @Inject constructor() {

    private val sessionDurationRecorder = DurationRecorder()
    private val frameProcessingDurationRecorder = DurationRecorder()
    private var totalFrameProcessingDurationMs: Long = 0

    val sessionDurationMs: Long
        get() = sessionDurationRecorder.durationMs()
    val averageFrameProcessingDurationMs: Long
        get() =
            if (frameCount > 0) totalFrameProcessingDurationMs / frameCount
            else 0

    var scenarioId: Long = -1
        private set
    var frameCount: Long = 0
        private set
    var isProcessingFrame: Boolean = false
        private set
    var eventFulfilledCount: Int = 0
        private set


    fun onSessionStart(scenario: Scenario) {
        scenarioId = scenario.id.databaseId
        sessionDurationRecorder.start()
    }

    fun onFrameProcessingStarted() {
        frameCount += 1
        isProcessingFrame = true
        frameProcessingDurationRecorder.start()
    }

    fun onActionsExecuted() {
        eventFulfilledCount += 1
    }

    fun onFrameProcessingStopped() {
        totalFrameProcessingDurationMs += frameProcessingDurationRecorder.durationMs()
        frameProcessingDurationRecorder.reset()
        isProcessingFrame = false
    }

    fun reset() {
        sessionDurationRecorder.reset()
        scenarioId = 0
        frameCount = 0
        isProcessingFrame = false
        totalFrameProcessingDurationMs = 0
        eventFulfilledCount = 0
    }
}
