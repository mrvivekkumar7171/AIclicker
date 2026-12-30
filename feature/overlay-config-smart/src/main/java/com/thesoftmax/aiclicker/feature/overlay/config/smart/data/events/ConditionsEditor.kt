package com.thesoftmax.aiclicker.feature.overlay.config.smart.data.events

import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.ConditionLink
import com.thesoftmax.aiclicker.core.domain.model.condition.removeConditionMergingLinks
import com.thesoftmax.aiclicker.core.domain.model.condition.withLinksByPosition
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.config.smart.data.base.ListEditor

import kotlinx.coroutines.flow.StateFlow

/**
 * Editor for the conditions of the edited event, keeping the conditions expression structure in place: the links of
 * the conditions (operators and parentheses) are positional.
 */
internal class ConditionsEditor(
    onListUpdated: (List<Condition>) -> Unit,
    parentItem: StateFlow<Event?>,
) : ListEditor<Condition, Event>(
    onListUpdated = onListUpdated,
    canBeEmpty = false,
    parentItem = parentItem,
) {

    /**
     * A new condition is added without parentheses: those it may have, such as from a copied condition, are
     * meaningless at its new position. Inserted before a condition, it takes the operator of the connector it splits,
     * staying at the level of that connector. Added at the end, it takes the operator of the last condition.
     */
    override fun prepareNewItem(item: Condition, items: List<Condition>, index: Int): Condition {
        val operator = items.getOrNull(index)?.link?.operator
            ?: items.lastOrNull()?.link?.operator
            ?: item.link.operator
        val newLink = ConditionLink(operator = operator)
        if (item.link == newLink) return item

        return item.copyWithLink(newLink)
    }

    /** Merge the connectors around the removed condition, the parentheses only around it cancelling out. */
    override fun removeItemAt(items: List<Condition>, index: Int): List<Condition> =
        items.removeConditionMergingLinks(index)

    /**
     * Update the order of the conditions. Only the conditions move: each position keeps the link it had before.
     * @param conditions the conditions, ordered by their new order.
     */
    fun updateOrder(conditions: List<Condition>) {
        val previousOrder = editedList.value ?: return
        updateList(conditions.withLinksByPosition(previousOrder))
    }
}
