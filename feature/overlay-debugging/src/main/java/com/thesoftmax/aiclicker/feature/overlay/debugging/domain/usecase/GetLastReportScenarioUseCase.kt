package com.thesoftmax.aiclicker.feature.overlay.debugging.domain.usecase

import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepository

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

import javax.inject.Inject

/**
 * The scenario referenced by the last debug report, and its events.
 * All flows emit null when there is no report, or when its scenario doesn't exist anymore.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class GetLastReportScenarioUseCase @Inject constructor(
    private val debuggingRepository: DebuggingRepository,
    private val smartRepository: SmartRepository,
) {

    fun scenario(): Flow<Scenario?> =
        debuggingRepository.getLastReportOverview().map { overview ->
            overview?.scenarioId?.let { id -> smartRepository.getScenario(id) }
        }

    fun events(): Flow<List<Event>?> =
        scenario().flatMapLatest { scenario ->
            scenario?.id?.databaseId?.let { dbId -> smartRepository.getEventsFlow(dbId) } ?: flowOf(null)
        }
}
