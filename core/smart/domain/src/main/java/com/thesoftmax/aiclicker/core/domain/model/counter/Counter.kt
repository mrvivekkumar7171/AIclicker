package com.thesoftmax.aiclicker.core.domain.model.counter

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.base.interfaces.Completable

/**
 * Configuration for a counter.
 * By default, all counters starts to 0. If the user customize the starting value, a config will be generated.
 */
data class Counter(
    val counterName: String,
    val defaultValue: Double,
    val scenarioId: Identifier,
): Completable {

    override fun isComplete(): Boolean =
        counterName.isNotBlank()
}