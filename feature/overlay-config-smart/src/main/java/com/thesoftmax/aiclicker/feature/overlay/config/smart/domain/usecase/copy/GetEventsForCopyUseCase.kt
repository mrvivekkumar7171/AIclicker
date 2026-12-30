package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.EventsForCopy

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map

import javax.inject.Inject

/** Get the complete events that can be copied, from the edited scenario and from the other scenarios. */
@OptIn(ExperimentalCoroutinesApi::class)
class GetEventsForCopyUseCase @Inject constructor(
    @Dispatcher(IO) dispatcherIo: CoroutineDispatcher,
    editionRepository: EditionRepository,
    smartRepository: SmartRepository,
) {

    private val editedScenarioId: Flow<Identifier?> = editionRepository.editionState.scenarioState
        .map { scenarioState -> scenarioState.value?.id }
        .distinctUntilChanged()

    private val editedEvents: Flow<List<Event>> = editionRepository.editionState.allEditedEventsFlow

    /**
     * Database ids of the groups of the edited scenario, as saved in the database.
     * An event is only linked to its scenario through its group.
     */
    private val editedScenarioDbGroupIds: Flow<Set<Long>> = editedScenarioId
        .flatMapLatest { scenarioId ->
            if (scenarioId == null) flowOf(emptyList())
            else smartRepository.getEventGroupsFlow(scenarioId.databaseId)
        }
        .map { groups -> groups.map { group -> group.id.databaseId }.toSet() }
        .flowOn(dispatcherIo)

    private val allEvents: Flow<List<Event>> = smartRepository.allEvents
        .flowOn(dispatcherIo)


    operator fun invoke(): Flow<EventsForCopy> =
        combine(editedEvents, editedScenarioDbGroupIds, allEvents) { allEditedEvents, scenarioGroupIds, dbEvents ->
            EventsForCopy(
                thisScenario = allEditedEvents
                    .filter { event -> event.isComplete() },
                otherScenario = dbEvents
                    .filter { event -> event.isComplete() && event.groupId.databaseId !in scenarioGroupIds },
            )
        }
}
