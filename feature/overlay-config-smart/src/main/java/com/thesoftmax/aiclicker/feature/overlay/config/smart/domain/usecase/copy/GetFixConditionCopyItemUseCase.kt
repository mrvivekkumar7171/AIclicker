package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy

import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getConditionIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.references.GetConditionMissingReferencesUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.condition.FixConditionCopyItem
import javax.inject.Inject

/** Get the item displaying a condition being copied, with the references it is missing once copied. */
class GetFixConditionCopyItemUseCase @Inject constructor(
    private val getConditionMissingReferencesUseCase: GetConditionMissingReferencesUseCase,
) {

    /** @param eventsToCopy the events copied alongside the condition. */
    operator fun invoke(condition: Condition, eventsToCopy: List<Event> = emptyList()): FixConditionCopyItem =
        FixConditionCopyItem(
            id = condition.id,
            icon = condition.getConditionIconRes(),
            name = condition.name,
            missingReferences = getConditionMissingReferencesUseCase(condition, eventsToCopy).missingReferences,
        )
}