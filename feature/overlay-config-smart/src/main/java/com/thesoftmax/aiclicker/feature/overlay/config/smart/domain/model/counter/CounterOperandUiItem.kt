package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter

import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.counter.ConditionPositionTypeDropdownItem


sealed class CounterOperandUiItem {
    data class StaticValue(val value: Double): CounterOperandUiItem()
    data class CounterValue(val counter: Counter?): CounterOperandUiItem()
    /**
     * @param condition the condition to get the position from, null if none is selected or if [isFirstDetected].
     * @param isFirstDetected true if the position is taken from the first detected condition of the event.
     * @param hasAvailableConditions false if the edited event has no detectable condition to select.
     */
    data class ConditionValue(
        val condition: ScreenConditionUiItem?,
        val isFirstDetected: Boolean,
        val positionType: ConditionPositionTypeDropdownItem,
        val hasAvailableConditions: Boolean,
    ): CounterOperandUiItem()
}