package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy

import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition


/** An Item (Action or Condition) that references another item that is not present in the results of a copy. */
sealed class ItemWithMissingReferences {

    /** The item referencing something missing. */
    abstract val item: Identifiable
    /** The missing referenced items. */
    abstract val missingReferences: List<MissingCopyReference>

    data class ActionItem(
        override val item: Action,
        override val missingReferences: List<MissingCopyReference>
    ) : ItemWithMissingReferences()

    data class ConditionItem(
        override val item: Condition,
        override val missingReferences: List<MissingCopyReference>
    ) : ItemWithMissingReferences()
}