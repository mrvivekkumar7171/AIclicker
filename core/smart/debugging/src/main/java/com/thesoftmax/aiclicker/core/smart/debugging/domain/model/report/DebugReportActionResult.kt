package com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report

sealed class DebugReportActionResult {

    data class CounterChange(
        val counterName: String,
        val previousValue: Double,
        val newValue: Double,
    ) : DebugReportActionResult()

    data class EventStateChange(
        val eventId: Long,
        val newValue: Boolean,
    ) : DebugReportActionResult()

    data class EventGroupStateChange(
        val groupId: Long,
        val newValue: Boolean,
    ) : DebugReportActionResult()
}