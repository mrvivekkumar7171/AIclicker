package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.condition

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.TriggerConditionUiItem

/**
 * @param items the conditions available for copy, by sections. Without sections when there is a search.
 * @param canBeCopied true when at least one condition is checked for copy.
 */
data class ConditionCopyUiState(
    val items: List<ConditionCopyItem>,
    val canBeCopied: Boolean,
)

/** Types of items in the condition copy list. */
sealed class ConditionCopyItem {

    /**
     * Header item, delimiting sections.
     * @param title the title for the header.
     */
    data class HeaderItem(@field:StringRes val title: Int) : ConditionCopyItem()

    /** A condition available for copy, checked or not for the copy. */
    sealed class ConditionItem : ConditionCopyItem() {

        abstract val id: Identifier
        abstract val checked: Boolean

        data class Screen(
            val uiCondition: ScreenConditionUiItem,
            override val checked: Boolean,
        ) : ConditionItem() {
            override val id: Identifier get() = uiCondition.id
        }

        data class Trigger(
            val uiCondition: TriggerConditionUiItem,
            override val checked: Boolean,
        ) : ConditionItem() {
            override val id: Identifier get() = uiCondition.id
        }
    }
}
