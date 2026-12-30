package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.number

import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter.CounterOperandUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.operation.ComparisonOperationDropdownItem

/** State of the [NumberConditionDialog]. */
data class NumberConditionUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    val operator: ComparisonOperationDropdownItem,
    /** The value compared with the detected number, either a static one or the value of a counter. */
    val operand: CounterOperandUiItem,
    val effectDescription: String,
    val numberFormat: NumberFormatDropdownItem,
    val shouldBeDetected: Boolean,
    val detectionAreaDescription: String,
    val detectionAreaError: Boolean,
    val threshold: Int,
)
