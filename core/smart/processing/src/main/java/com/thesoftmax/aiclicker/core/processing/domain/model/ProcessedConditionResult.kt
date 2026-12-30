package com.thesoftmax.aiclicker.core.processing.domain.model

import android.graphics.Point
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition

/** Result of the processing of a condition, provided by the detection engine. */
sealed class ProcessedConditionResult {

    /** Tells if the condition has been fulfilled or not.*/
    abstract val isFulfilled: Boolean

    /**
     * Results for an ScreenCondition.
     *
     * @param haveBeenDetected true if the condition have been detected, false if not.
     * @param condition the condition that triggered this result.
     * @param confidenceRate the confidence rate of the detection algorithm on this result. Between [0 - 100].
     * @param position the position at which the condition have been detected. Null if not detected.
     */
    data class Screen(
        override val isFulfilled: Boolean,
        val haveBeenDetected: Boolean,
        val condition: ScreenCondition,
        val confidenceRate: Double,
        val position: Point?,
        val size: Point?,
    ) : ProcessedConditionResult()

    /**
     * Results for a TriggerCondition.
     *
     * @param condition the condition that triggered this result.
     */
    data class Trigger(
        override val isFulfilled: Boolean,
        val condition: TriggerCondition,
    )  : ProcessedConditionResult()
}