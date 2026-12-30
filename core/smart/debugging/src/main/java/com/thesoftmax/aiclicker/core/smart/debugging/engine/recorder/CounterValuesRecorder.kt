package com.thesoftmax.aiclicker.core.smart.debugging.engine.recorder

import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportActionResult
import javax.inject.Inject

internal class CounterValuesRecorder @Inject constructor() {

    private val _counterNames: MutableSet<String> = mutableSetOf()
    val counterNames: Set<String> = _counterNames

    private val _eventCounterChanges: MutableList<DebugReportActionResult.CounterChange> = mutableListOf()
    val eventCounterChanges: List<DebugReportActionResult.CounterChange> = _eventCounterChanges


    fun onSessionStarted(counters: List<Counter>) {
        reset()
        _counterNames.addAll(counters.map { counter -> counter.counterName })
    }

    fun onEventProcessingStarted() {
        _eventCounterChanges.clear()
    }

    fun onCounterValueChanged(counterName: String, previousValue: Double, newValue: Double) {
        _eventCounterChanges.add(
            DebugReportActionResult.CounterChange(
                counterName = counterName,
                previousValue = previousValue,
                newValue = newValue,
            )
        )
    }

    fun reset() {
        _counterNames.clear()
        _eventCounterChanges.clear()
    }
}