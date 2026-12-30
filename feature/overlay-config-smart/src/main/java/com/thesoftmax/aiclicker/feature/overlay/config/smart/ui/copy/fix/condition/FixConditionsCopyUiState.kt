package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.condition

import androidx.annotation.DrawableRes

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.MissingCopyReference

data class FixConditionsCopyUiState(
    val items: List<FixConditionCopyItem>,
    val canBeCopied: Boolean,
)

/**
 * A condition being copied.
 * @param icon the icon of the condition type.
 * @param missingReferences the items referenced by the condition that can't be found in the edited event.
 */
data class FixConditionCopyItem(
    val id: Identifier,
    @param:DrawableRes val icon: Int,
    val name: String,
    val missingReferences: List<MissingCopyReference>,
) {
    val isValidForCopy: Boolean
        get() = missingReferences.isEmpty()
}
