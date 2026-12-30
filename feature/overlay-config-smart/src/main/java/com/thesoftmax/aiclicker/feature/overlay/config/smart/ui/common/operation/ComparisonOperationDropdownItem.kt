package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.operation

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownItem
import com.thesoftmax.aiclicker.core.domain.model.counter.ComparisonOperation
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.toNameRes

/** Item of the Compose dropdown selecting the [operation] comparing a counter value with an operand. */
data class ComparisonOperationDropdownItem(
    val operation: ComparisonOperation,
) : DropdownItem(title = operation.toNameRes())

/** The comparison operations, from the greatest to the lowest. */
internal val comparisonOperationDropdownItems: List<ComparisonOperationDropdownItem> = listOf(
    ComparisonOperation.GREATER,
    ComparisonOperation.GREATER_OR_EQUALS,
    ComparisonOperation.EQUALS,
    ComparisonOperation.LOWER_OR_EQUALS,
    ComparisonOperation.LOWER,
).map(::ComparisonOperationDropdownItem)
