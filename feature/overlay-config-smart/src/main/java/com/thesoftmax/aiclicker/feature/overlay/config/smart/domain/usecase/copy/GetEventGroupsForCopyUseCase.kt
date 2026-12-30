package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.EventGroupsForCopy

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map

import javax.inject.Inject

class GetEventGroupsForCopyUseCase @Inject constructor(
    @Dispatcher(IO) dispatcherIo: CoroutineDispatcher,
    editionRepository: EditionRepository,
    smartRepository: SmartRepository,
) {

    private val editedScenarioId: Flow<Identifier?> = editionRepository.editionState.scenarioState
        .map { scenarioState -> scenarioState.value?.id }
        .distinctUntilChanged()

    private val editedGroups: Flow<List<EventGroup>> = editionRepository.editionState.allEditedEventGroupsFlow

    private val allGroups: Flow<List<EventGroup>> = smartRepository.allEventGroups
        .flowOn(dispatcherIo)


    operator fun invoke(): Flow<EventGroupsForCopy> =
        combine(editedGroups, editedScenarioId, allGroups) { allEditedGroups, scenarioId, dbGroups ->
            EventGroupsForCopy(
                thisScenario = allEditedGroups
                    .filter { group -> group.isComplete() },
                otherScenario = dbGroups
                    .filter { group -> group.isComplete() && group.scenarioId.databaseId != scenarioId?.databaseId },
            )
        }
}
