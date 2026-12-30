package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.counter

import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter.CounterOperandUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.operation.ComparisonOperationDropdownItem

/** State of the [CounterReachedConditionDialog]. */
data class CounterReachedConditionUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    /** The counter to check, null if none is selected or if it doesn't exist anymore. */
    val counter: Counter?,
    val operator: ComparisonOperationDropdownItem,
    /** The value compared with the counter value, either a static one or the value of another counter. */
    val operand: CounterOperandUiItem,
    val effectDescription: String,
)
