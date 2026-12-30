package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter

import com.thesoftmax.aiclicker.core.domain.model.counter.Counter

/**
 * A counter of the edited scenario, with the actions and conditions using it.
 *
 * @param readReferences the elements reading the value of the counter.
 * @param writeReferences the elements changing the value of the counter.
 */
data class ReferencedCounter(
    val counter: Counter,
    val readReferences: Set<CounterReference>,
    val writeReferences: Set<CounterReference>,
) {
    val referencesCount: Int = readReferences.size + writeReferences.size
    val isReferenced: Boolean = referencesCount > 0
}
