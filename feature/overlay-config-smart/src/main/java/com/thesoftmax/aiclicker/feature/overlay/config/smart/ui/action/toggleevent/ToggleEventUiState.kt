package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.toggleevent

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent

/**
 * State of the [ToggleEventDialog].
 *
 * @param toggleAllType the type applied to all groups and events of the scenario, null if they are picked one by one.
 * While set, the list is locked and every row displays this type.
 * @param changesCount the number of groups and events with a picked type.
 * @param groups the groups of the scenario, with their events.
 */
data class ToggleEventUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    val toggleAllType: ToggleEvent.ToggleType?,
    val changesCount: Int,
    val groups: List<GroupToggleUiItem>,
) {
    val isListLocked: Boolean
        get() = toggleAllType != null
}

/**
 * @param toggleType the type displayed on the group switch, null if its state is not changed.
 * @param hiddenChangesCount the number of changed events hidden because the group is collapsed. 0 when expanded, or
 * when the list is locked.
 */
data class GroupToggleUiItem(
    val groupId: Identifier,
    val name: String,
    val isExpanded: Boolean,
    val hiddenChangesCount: Int,
    val toggleType: ToggleEvent.ToggleType?,
    val events: List<EventToggleUiItem>,
)
