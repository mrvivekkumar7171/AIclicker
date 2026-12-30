package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.live

import android.graphics.Rect
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition

/** Event Condition results during a live debugging session. */
sealed interface DebugLiveEventConditionResult {

    /** The condition that triggered this result. */
    val condition: Condition
    /** Tells if the condition have been fulfilled or not. */
    val isFulfilled: Boolean

    /**
     * @param isDetected tells if the image of this condition have been detected or not.
     * @param confidenceRate the confidence rate of the detection algorithm on this result. Between [0 - 100].
     * @param detectionArea the area of the image that have been detected. Null if not detected.
     */
    data class Screen(
        override val condition: ScreenCondition,
        override val isFulfilled: Boolean,
        val isDetected: Boolean,
        val confidenceRate: Double,
        val detectionArea: Rect?,
    ) : DebugLiveEventConditionResult

    data class Trigger(
        override val condition: TriggerCondition,
        override val isFulfilled: Boolean,
    ) : DebugLiveEventConditionResult

}