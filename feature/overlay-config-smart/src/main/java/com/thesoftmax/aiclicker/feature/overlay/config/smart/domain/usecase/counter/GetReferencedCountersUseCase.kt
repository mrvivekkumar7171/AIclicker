package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.counter

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter.ReferencedCounter

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

/** The counters of the edited scenario, sorted by name, with their read and write references. */
class GetReferencedCountersUseCase @Inject constructor(
    private val editionRepository: EditionRepository,
    private val getCounterReadReferencesUseCase: GetCounterReadReferencesUseCase,
    private val getCounterWriteReferencesUseCase: GetCounterWriteReferencesUseCase,
) {

    operator fun invoke(): Flow<List<ReferencedCounter>> =
        combine(
            editionRepository.editionState.allEditedCountersFlow,
            getCounterReadReferencesUseCase(),
            getCounterWriteReferencesUseCase(),
        ) { counters, readRefs, writeRefs ->
            counters
                .map { counter ->
                    ReferencedCounter(
                        counter = counter,
                        readReferences = readRefs[counter.counterName] ?: emptySet(),
                        writeReferences = writeRefs[counter.counterName] ?: emptySet(),
                    )
                }
                .sortedBy { it.counter.counterName }
        }
}
