package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.counter

import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownItem
import com.thesoftmax.aiclicker.core.domain.model.counter.CounterOperationValue.Condition.PositionType
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** Item of the Compose dropdown selecting the [positionType] of a condition used as a counter operand. */
data class ConditionPositionTypeDropdownItem(
    val positionType: PositionType,
) : DropdownItem(title = positionType.toTitleRes(), helperText = positionType.toHelperTextRes())

internal val conditionPositionTypeDropdownItems: List<ConditionPositionTypeDropdownItem> = listOf(
    PositionType.CONDITION_CENTER_X,
    PositionType.CONDITION_CENTER_Y,
    PositionType.CONDITION_LEFT,
    PositionType.CONDITION_RIGHT,
    PositionType.CONDITION_TOP,
    PositionType.CONDITION_BOTTOM,
).map(::ConditionPositionTypeDropdownItem)

@StringRes
private fun PositionType.toTitleRes(): Int =
    when (this) {
        PositionType.CONDITION_LEFT -> R.string.dropdown_condition_position_type_item_left
        PositionType.CONDITION_RIGHT -> R.string.dropdown_condition_position_type_item_right
        PositionType.CONDITION_CENTER_X -> R.string.dropdown_condition_position_type_item_center_x
        PositionType.CONDITION_TOP -> R.string.dropdown_condition_position_type_item_top
        PositionType.CONDITION_BOTTOM -> R.string.dropdown_condition_position_type_item_bottom
        PositionType.CONDITION_CENTER_Y -> R.string.dropdown_condition_position_type_item_center_y
    }

@StringRes
private fun PositionType.toHelperTextRes(): Int =
    when (this) {
        PositionType.CONDITION_LEFT -> R.string.dropdown_condition_position_type_item_left_desc
        PositionType.CONDITION_RIGHT -> R.string.dropdown_condition_position_type_item_right_desc
        PositionType.CONDITION_CENTER_X -> R.string.dropdown_condition_position_type_item_center_x_desc
        PositionType.CONDITION_TOP -> R.string.dropdown_condition_position_type_item_top_desc
        PositionType.CONDITION_BOTTOM -> R.string.dropdown_condition_position_type_item_bottom_desc
        PositionType.CONDITION_CENTER_Y -> R.string.dropdown_condition_position_type_item_center_y_desc
    }
