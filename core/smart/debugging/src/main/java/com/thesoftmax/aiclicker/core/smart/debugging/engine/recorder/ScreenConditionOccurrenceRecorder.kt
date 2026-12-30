package com.thesoftmax.aiclicker.core.smart.debugging.engine.recorder

import com.thesoftmax.aiclicker.core.processing.domain.model.ProcessedConditionResult
import javax.inject.Inject


internal class ScreenConditionOccurrenceRecorder @Inject constructor() {

    private val conditionDurationRecorder: DurationRecorder = DurationRecorder()

    private val detectionDurationsMs: MutableMap<Long, Long> = mutableMapOf()


    fun onEventProcessingStarted() {
        reset()
    }

    fun onImageConditionProcessingStarted() {
        conditionDurationRecorder.start()
    }

    fun onImageConditionProcessingCompleted(result: ProcessedConditionResult.Screen) {
        detectionDurationsMs[result.condition.id.databaseId] = conditionDurationRecorder.durationMs()
        conditionDurationRecorder.reset()
    }

    /** @return the detection duration of the screen condition for the current event, or 0 if it wasn't recorded. */
    fun getDetectionDurationMs(conditionId: Long): Long =
        detectionDurationsMs[conditionId] ?: 0L

    fun reset() {
        conditionDurationRecorder.reset()
        detectionDurationsMs.clear()
    }
}
