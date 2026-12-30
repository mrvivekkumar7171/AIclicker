package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report

/** Base class for the result of a condition processing during a session with debug report enabled. */
sealed class DebugReportConditionResult {

    /** The unique database identifier of the condition. */
    abstract val conditionId: Long
    /** Tells if the condition have been fulfilled or not. */
    abstract val isFulFilled: Boolean

    /** Result for a TriggerCondition. */
    data class TriggerCondition(
        override val conditionId: Long,
        override val isFulFilled: Boolean,
    ) : DebugReportConditionResult()

    /**
     * Result for an ScreenCondition.
     *
     * @param detectionDurationMs The duration of the detection for this condition in milliseconds.
     * @param confidenceRate The confidence rate in percent (0-100) of the detection for this condition.
     */
    data class ScreenCondition(
        override val conditionId: Long,
        override val isFulFilled: Boolean,
        val detectionDurationMs: Long,
        val confidenceRate: Double,
    ) : DebugReportConditionResult()
}