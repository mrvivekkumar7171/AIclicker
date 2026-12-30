package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.eventgroup.move

import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.events.UiEventGroup

/**
 * State of the [MoveEventGroupDialog].
 *
 * @param groups the groups the events can be moved to, by priority. The group currently containing them is excluded.
 */
data class MoveEventGroupUiState(
    val groups: List<UiEventGroup>,
)
