package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition

import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

import javax.inject.Inject

/**
 * The screen conditions of the edited event that must be detected. Only those have a position on the screen once the
 * event is fulfilled, and can be used as a target by the actions.
 */
class GetDetectedScreenConditionsUseCase @Inject constructor(
    private val editionRepository: EditionRepository,
) {

    /** @return the detected conditions of the edited event, empty if there is none or if it isn't a screen event. */
    operator fun invoke(): Flow<List<ScreenCondition>> =
        editionRepository.editionState.editedEventScreenConditionsState
            .map { state -> state.value?.filter { it.shouldBeDetected } ?: emptyList() }
}
