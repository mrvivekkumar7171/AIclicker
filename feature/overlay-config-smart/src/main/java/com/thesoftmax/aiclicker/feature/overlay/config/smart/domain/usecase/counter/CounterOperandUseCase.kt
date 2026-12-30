package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.counter

import com.thesoftmax.aiclicker.core.domain.model.action.position.ConditionTarget
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.counter.CounterOperationValue
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter.CounterOperandType
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter.CounterOperandUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition.GetScreenConditionUiItemUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.counter.ConditionPositionTypeDropdownItem
import javax.inject.Inject

/** The operand of a counter operation, shared by the dialogs comparing or changing a counter value. */
class CounterOperandUseCase @Inject constructor(
    private val editionRepository: EditionRepository,
    private val getScreenConditionUiItem: GetScreenConditionUiItemUseCase,
) {

    /**
     * @return the operand replacing [current] when the user selects the operand [type], with its default value. Null
     * if [current] is already of this type, as its value must be kept.
     */
    fun changeOperandType(current: CounterOperationValue, type: CounterOperandType): CounterOperationValue? =
        when (type) {
            CounterOperandType.STATIC ->
                if (current is CounterOperationValue.Number) null
                else CounterOperationValue.Number(0.0)

            CounterOperandType.COUNTER ->
                if (current is CounterOperationValue.Counter) null
                else CounterOperationValue.Counter("")

            CounterOperandType.CONDITION ->
                if (current is CounterOperationValue.Condition) null
                else CounterOperationValue.Condition(
                    target = null,
                    positionType = CounterOperationValue.Condition.PositionType.CONDITION_CENTER_X,
                )
        }

    /**
     * @param availableConditions the conditions that can be selected as a condition operand.
     * @return the operand [value] to display, with its counter from the edited scenario.
     */
    fun toUiOperand(
        value: CounterOperationValue,
        availableConditions: List<ScreenCondition> = emptyList(),
    ): CounterOperandUiItem =
        when (value) {
            is CounterOperationValue.Number -> CounterOperandUiItem.StaticValue(value.value)

            is CounterOperationValue.Counter ->
                CounterOperandUiItem.CounterValue(editionRepository.editionState.getCounter(value.counterName))

            is CounterOperationValue.Condition -> CounterOperandUiItem.ConditionValue(
                condition = (value.target as? ConditionTarget.Specific)
                    ?.let { target -> availableConditions.find { it.id == target.conditionId } }
                    ?.let { condition -> getScreenConditionUiItem(condition) },
                isFirstDetected = value.target == ConditionTarget.FirstDetected,
                positionType = ConditionPositionTypeDropdownItem(value.positionType),
                hasAvailableConditions = availableConditions.isNotEmpty(),
            )
        }
}