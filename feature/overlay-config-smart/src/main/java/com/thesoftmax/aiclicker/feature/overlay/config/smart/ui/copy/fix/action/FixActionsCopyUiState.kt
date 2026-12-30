package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.action

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.MissingCopyReference
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem

data class FixActionsCopyUiState(
    val items: List<FixActionCopyItem>,
    val canBeCopied: Boolean,
)

/**
 * An action being copied.
 * @param uiAction the details for the action.
 * @param missingReferences the items referenced by the action that can't be found in the edited event.
 */
data class FixActionCopyItem(
    val uiAction: ActionUiItem,
    val missingReferences: List<MissingCopyReference>,
) {
    val isValidForCopy: Boolean
        get() = missingReferences.isEmpty()
}
