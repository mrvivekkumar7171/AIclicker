package com.thesoftmax.aiclicker.core.smart.debugging.domain.usecase

import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepository
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugEventOccurrenceCounterState
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportCounterInitialValue
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportEventOccurrence
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportOverview

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

/**
 * Get the state of all counters for the given event occurrence.
 * The output will be ordered by name.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class GetDebugOccurrenceAllCounterStateUseCase @Inject constructor(debuggingRepository: DebuggingRepository) {

    private val overview: Flow<DebugReportOverview?> = debuggingRepository.getLastReportOverview()
    private val countersInitialValues: Flow<List<DebugReportCounterInitialValue>?> =
        debuggingRepository.getLastReportCountersInitialValues()
    private val eventOccurrences: Flow<List<DebugReportEventOccurrence>?> =
        debuggingRepository.getLastReportEventsOccurrences()

    operator fun invoke(eventOccurrence: DebugReportEventOccurrence): Flow<List<DebugEventOccurrenceCounterState>> =
        combine(overview, countersInitialValues, eventOccurrences) { overview, initialValues, occurrences ->
            if (overview == null || occurrences == null) return@combine emptyList()

            val initialValuesByName = initialValues?.associateBy { it.counterName } ?: emptyMap()

            // Initialize all counters state using their actual initial values
            val countersStateMap = mutableMapOf<String, DebugEventOccurrenceCounterState>()
            overview.counterNames.forEach { counterName ->
                countersStateMap[counterName] = DebugEventOccurrenceCounterState(
                    counterName = counterName,
                    currentValue = initialValuesByName[counterName]?.initialValue ?: 0.0,
                )
            }

            // Update counters state up to requested event occurrence
            var isRequestedOccurrence: Boolean
            for (occurrence in occurrences) {
                isRequestedOccurrence = occurrence == eventOccurrence

                // If several action changes the same counter, we need to merge them
                val occurrenceChanges = mutableMapOf<String, DebugEventOccurrenceCounterState>()
                occurrence.counterChanges.forEach { counterChange ->

                    // Only provide a previous value if this event occurrence changed it
                    // If we already have a change for this occurrence, keep the previous value.
                    val previousChange = occurrenceChanges[counterChange.counterName]
                    occurrenceChanges[counterChange.counterName] = DebugEventOccurrenceCounterState(
                        counterName = counterChange.counterName,
                        currentValue = counterChange.newValue,
                        previousValue = when {
                            isRequestedOccurrence && previousChange != null -> previousChange.previousValue
                            isRequestedOccurrence -> counterChange.previousValue
                            else -> null
                        }
                    )
                }

                // Report merged changes in global state
                countersStateMap.putAll(occurrenceChanges)

                if (isRequestedOccurrence) break
            }

            // Convert to list and ordered it by name
            countersStateMap.values.sortedBy { state -> state.counterName }
        }

}
