package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.availability

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class IsActionCopyAvailableUseCase @Inject constructor(
    @Dispatcher(IO) dispatcherIo: CoroutineDispatcher,
    editionRepository: EditionRepository,
    smartRepository: SmartRepository,
) {

    private val haveEditedActions: Flow<Boolean> = editionRepository.editionState.allEditedEventsFlow
        .map { editedEvents -> editedEvents.find { event -> event.actions.isNotEmpty() } != null }

    private val haveDatabaseActions: Flow<Boolean> = smartRepository.actionsCount
        .flowOn(dispatcherIo)
        .map { actionCount ->  actionCount > 0 }

    operator fun invoke(): Flow<Boolean> =
        combine(haveEditedActions, haveDatabaseActions) { haveEdited, haveDatabase ->
            haveEdited || haveDatabase
        }

}