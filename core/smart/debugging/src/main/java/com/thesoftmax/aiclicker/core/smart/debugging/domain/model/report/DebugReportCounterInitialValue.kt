package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report

/**
 * The initial value of a counter at the start of a detection session.
 *
 * @param counterName the name of the counter.
 * @param initialValue the value the counter started at when the session began.
 */
data class DebugReportCounterInitialValue(
    val counterName: String,
    val initialValue: Double,
)
