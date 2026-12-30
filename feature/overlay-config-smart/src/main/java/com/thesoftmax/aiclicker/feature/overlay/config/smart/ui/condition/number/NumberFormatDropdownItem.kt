package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.number

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownItem
import com.thesoftmax.aiclicker.core.domain.model.condition.NumberFormatType
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** Item of the Compose dropdown selecting the format of the numbers detected by a number condition. */
sealed class NumberFormatDropdownItem(title: Int, helperText: Int) : DropdownItem(title, helperText) {
    data object Auto : NumberFormatDropdownItem(
        R.string.dropdown_item_number_format_auto,
        R.string.dropdown_item_number_format_auto_helper,
    )
    data object DotDecimal : NumberFormatDropdownItem(
        R.string.dropdown_item_number_format_dot_decimal,
        R.string.dropdown_item_number_format_dot_decimal_helper,
    )
    data object CommaDecimal : NumberFormatDropdownItem(
        R.string.dropdown_item_number_format_comma_decimal,
        R.string.dropdown_item_number_format_comma_decimal_helper,
    )
}

internal fun allNumberFormatDropdownItems(): List<NumberFormatDropdownItem> = listOf(
    NumberFormatDropdownItem.Auto,
    NumberFormatDropdownItem.DotDecimal,
    NumberFormatDropdownItem.CommaDecimal,
)

internal fun NumberFormatType.toDropdownItem(): NumberFormatDropdownItem =
    when (this) {
        NumberFormatType.AUTO -> NumberFormatDropdownItem.Auto
        NumberFormatType.DOT_DECIMAL -> NumberFormatDropdownItem.DotDecimal
        NumberFormatType.COMMA_DECIMAL -> NumberFormatDropdownItem.CommaDecimal
    }

internal fun NumberFormatDropdownItem.toNumberFormatType(): NumberFormatType =
    when (this) {
        NumberFormatDropdownItem.Auto -> NumberFormatType.AUTO
        NumberFormatDropdownItem.DotDecimal -> NumberFormatType.DOT_DECIMAL
        NumberFormatDropdownItem.CommaDecimal -> NumberFormatType.COMMA_DECIMAL
    }
