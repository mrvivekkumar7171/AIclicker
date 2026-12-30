package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.legacy

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem

/**
 * State of the [SmartActionsLegacyDialog].
 *
 * @param actions the actions of the edited event, by execution order.
 * @param isCopyVisible true if there is at least one action to copy.
 */
data class SmartActionsLegacyUiState(
    val actions: List<ActionUiItem>,
    val isCopyVisible: Boolean,
)
