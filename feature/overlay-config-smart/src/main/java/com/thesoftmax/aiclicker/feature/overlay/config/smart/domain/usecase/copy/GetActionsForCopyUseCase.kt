package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.ActionsForCopy

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class GetActionsForCopyUseCase @Inject constructor(
    @Dispatcher(IO) dispatcherIo: CoroutineDispatcher,
    editionRepository: EditionRepository,
    smartRepository: SmartRepository,
) {

    private val editedScenarioEventsId: Flow<List<Identifier?>> = editionRepository.editionState.allEditedEventsFlow
        .map { events -> events.map { event -> event.id } }

    private val editedEventId: Flow<Identifier?> = editionRepository.editionState.editedEventState
        .map { eventState -> eventState.value?.id }

    private val editedEventActions: Flow<List<Action>> = editionRepository.editionState.editedEventState
        .map { eventState -> eventState.value?.actions ?: emptyList() }

    private val editedScenarioActions: Flow<List<Action>> = editionRepository.editionState.allEditedEventsFlow
        .map { events -> events.fold(initial = emptyList(), operation = { acc, current -> acc + current.actions }) }

    private val allActions: Flow<List<Action>> = smartRepository.allActions
        .flowOn(dispatcherIo)


    operator fun invoke(): Flow<ActionsForCopy> = combine(
        editedScenarioEventsId,
        editedEventId,
        editedEventActions,
        editedScenarioActions,
        allActions,
    ) { scenarioEventsId, eventId, eventActions, scenarioActions, allActions ->
        ActionsForCopy(
            thisEvent = eventActions
                .filterActionsForCopy(),
            thisScenario = scenarioActions
                .filter { action -> action.eventId != eventId }
                .filterActionsForCopy(),
            otherScenario = allActions
                .filter { action -> !scenarioEventsId.contains(action.eventId) }
                .filterActionsForCopy(),
        )
    }

    private fun List<Action>.filterActionsForCopy(): List<Action> =
        filter { action ->
            when {
                // Remove invalid
                !action.isComplete() -> false
                // Ok for copy
                else -> true
            }
        }
}