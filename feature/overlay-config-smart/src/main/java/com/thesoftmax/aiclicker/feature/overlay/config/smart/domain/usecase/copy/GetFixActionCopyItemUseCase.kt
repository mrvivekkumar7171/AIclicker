package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy

import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.domain.model.event.EventGroup
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action.GetActionUiItemUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.references.GetActionMissingReferencesUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.action.FixActionCopyItem
import javax.inject.Inject

/** Get the item displaying an action being copied, with the references it is missing once copied. */
class GetFixActionCopyItemUseCase @Inject constructor(
    private val getActionMissingReferencesUseCase: GetActionMissingReferencesUseCase,
    private val getActionUiItem: GetActionUiItemUseCase,
) {

    /**
     * @param eventsToCopy the events copied alongside the action, its references to them are valid.
     * @param parent the event of the action, to describe the conditions it refers to.
     * @param eventGroupsToCopy the event groups copied alongside the action, its references to them are valid.
     */
    suspend operator fun invoke(
        action: Action,
        eventsToCopy: List<Event>,
        parent: Event? = null,
        eventGroupsToCopy: List<EventGroup> = emptyList(),
    ): FixActionCopyItem {
        val missingReferences =
            getActionMissingReferencesUseCase(action, eventsToCopy, eventGroupsToCopy).missingReferences
        return FixActionCopyItem(
            uiAction = getActionUiItem(action = action, parent = parent, isInError = missingReferences.isNotEmpty()),
            missingReferences = missingReferences,
        )
    }
}