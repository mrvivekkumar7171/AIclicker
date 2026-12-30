package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.unreachable

import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup
import javax.inject.Inject

class IsEventRelatedToUnreachableItemUseCase @Inject constructor(
    private val isActionRelatedToUnreachableItemUseCase: IsActionRelatedToUnreachableItemUseCase,
    private val isConditionRelatedToUnreachableItemUseCase: IsConditionRelatedToUnreachableItemUseCase,
) {

    operator fun invoke(
        event: Event,
        eventsToCopy: List<Event> = emptyList(),
        eventGroupsToCopy: List<EventGroup> = emptyList(),
    ): Boolean {
        event.conditions.forEach { condition ->
            if (isConditionRelatedToUnreachableItemUseCase(condition)) return true
        }

        event.actions.forEach { action ->
            if (isActionRelatedToUnreachableItemUseCase(action, eventsToCopy, eventGroupsToCopy)) return true
        }

        return false
    }

}