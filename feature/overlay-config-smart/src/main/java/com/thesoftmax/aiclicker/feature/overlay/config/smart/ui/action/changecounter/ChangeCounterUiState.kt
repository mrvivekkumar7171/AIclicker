package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.changecounter

import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter.CounterOperandUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.counter.CounterOperationDropdownItem

/** State of the [ChangeCounterDialog]. */
data class ChangeCounterUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    /** The counter to change, null if none is selected or if it doesn't exist anymore. */
    val counter: Counter?,
    val operator: CounterOperationDropdownItem,
    /** The value applied to the counter: a static one, the value of another counter or the position of a condition. */
    val operand: CounterOperandUiItem,
    /** True when the parent event is a screen event, false for trigger events. */
    val effectDescription: String,
)
