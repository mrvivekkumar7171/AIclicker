package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.eventchildren

import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.action.FixActionCopyItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.condition.FixConditionCopyItem

/** @param items the conditions of the event, followed by its actions. */
data class FixEventChildrenCopyUiState(
    val items: List<FixEventChildCopyItem>,
    val canBeCopied: Boolean,
)

/** A condition or an action of the event being copied. */
sealed class FixEventChildCopyItem {

    abstract val isValidForCopy: Boolean

    data class Condition(val item: FixConditionCopyItem) : FixEventChildCopyItem() {
        override val isValidForCopy: Boolean
            get() = item.isValidForCopy
    }

    data class Action(val item: FixActionCopyItem) : FixEventChildCopyItem() {
        override val isValidForCopy: Boolean
            get() = item.isValidForCopy
    }
}
