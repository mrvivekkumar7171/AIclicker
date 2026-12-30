package com.thesoftmax.aiclicker.core.processing.data.processor.state

import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.core.processing.domain.SmartProcessingListener


interface ICountersState {
    fun getCounterValue(counterName: String): Double?
    fun setCounterValue(counterName: String, value: Double)
}

internal class CountersState(
    counters: List<Counter>,
    private val listener: SmartProcessingListener?,
) : ICountersState {

    private val counterMap: MutableMap<String, Double> = mutableMapOf<String, Double>().apply {
        counters.forEach { counter ->
            put(counter.counterName, counter.defaultValue)
        }
    }

    override fun getCounterValue(counterName: String): Double? =
        counterMap[counterName]

    override fun setCounterValue(counterName: String, value: Double) {
        if (!counterMap.containsKey(counterName)) return

        // Values are initialized with starting value, previous should never be null
        val previous = counterMap.put(counterName, value) ?: return
        listener?.onCounterValueChanged(counterName, previous, value)
    }
}