package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.counter

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownItem
import com.thesoftmax.aiclicker.core.domain.model.action.ChangeCounter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.toNameRes

/** Item of the Compose dropdown selecting the [operation] applied to a counter value with an operand. */
data class CounterOperationDropdownItem(
    val operation: ChangeCounter.OperationType,
) : DropdownItem(title = operation.toNameRes())

internal val counterOperationDropdownItems: List<CounterOperationDropdownItem> = listOf(
    ChangeCounter.OperationType.ADD,
    ChangeCounter.OperationType.MINUS,
    ChangeCounter.OperationType.SET,
).map(::CounterOperationDropdownItem)
