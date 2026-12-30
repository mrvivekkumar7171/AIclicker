package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.ConditionsForCopy

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class GetTriggerConditionsForCopyUseCase @Inject constructor(
    @Dispatcher(IO) dispatcherIo: CoroutineDispatcher,
    editionRepository: EditionRepository,
    smartRepository: SmartRepository,
) {

    private val editedScenarioEventsId: Flow<List<Identifier?>> = editionRepository.editionState.allEditedEventsFlow
        .map { events -> events.map { event -> event.id } }

    private val editedEventId: Flow<Identifier?> = editionRepository.editionState.editedEventState
        .map { eventState -> eventState.value?.id }

    private val editedEventConditions: Flow<List<TriggerCondition>> = editionRepository.editionState.editedEventState
        .map { eventState -> eventState.value?.conditions?.filterIsInstance<TriggerCondition>() ?: emptyList() }

    private val editedScenarioConditions: Flow<List<TriggerCondition>> = editionRepository.editionState.allEditedEventsFlow
        .map { events -> events.flatMap { event -> event.conditions.filterIsInstance<TriggerCondition>() } }

    private val allConditions: Flow<List<TriggerCondition>> = smartRepository.allConditions
        .map { conditions -> conditions.filterIsInstance<TriggerCondition>() }
        .flowOn(dispatcherIo)


    operator fun invoke(): Flow<ConditionsForCopy<TriggerCondition>> = combine(
        editedScenarioEventsId,
        editedEventId,
        editedEventConditions,
        editedScenarioConditions,
        allConditions,
    ) { scenarioEventsId, eventId, eventConditions, scenarioConditions, allConditions ->
        ConditionsForCopy(
            thisEvent = eventConditions
                .filterConditionsForCopy(),
            thisScenario = scenarioConditions
                .filter { condition -> condition.eventId != eventId }
                .filterConditionsForCopy(),
            otherScenario = allConditions
                .filter { condition -> !scenarioEventsId.contains(condition.eventId) }
                .filterConditionsForCopy(),
        )
    }

    private fun List<TriggerCondition>.filterConditionsForCopy(): List<TriggerCondition> =
        filter { condition ->
            when {
                // Remove invalid
                !condition.isComplete() -> false
                // Ok for copy
                else -> true
            }
        }
}