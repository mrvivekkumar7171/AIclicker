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

/** Tells if there is at least one event, in the edited scenario or in the database, that can be copied. */
class IsEventCopyAvailableUseCase @Inject constructor(
    @Dispatcher(IO) dispatcherIo: CoroutineDispatcher,
    editionRepository: EditionRepository,
    smartRepository: SmartRepository,
) {

    private val haveEditedEvents: Flow<Boolean> = editionRepository.editionState.allEditedEventsFlow
        .map { editedEvents -> editedEvents.isNotEmpty() }

    private val haveDatabaseEvents: Flow<Boolean> = smartRepository.eventsCount
        .flowOn(dispatcherIo)
        .map { eventCount -> eventCount > 0 }

    operator fun invoke(): Flow<Boolean> =
        combine(haveEditedEvents, haveDatabaseEvents) { haveEdited, haveDatabase ->
            haveEdited || haveDatabase
        }
}
