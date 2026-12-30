package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer
import androidx.compose.ui.text.input.KeyboardType

/**
 * Rejects any user input that isn't a decimal number, and requests the decimal keyboard.
 *
 * The text being typed is accepted even if it is not a valid number yet ("", "-", "1."): the value must still be parsed
 * with [String.toDoubleOrNull] by the caller.
 *
 * @param allowNegative true to accept a leading minus sign.
 */
fun InputTransformation.Companion.decimal(allowNegative: Boolean = true): InputTransformation =
    DecimalInputTransformation(allowNegative)

private data class DecimalInputTransformation(private val allowNegative: Boolean) : InputTransformation {

    override val keyboardOptions: KeyboardOptions =
        KeyboardOptions(keyboardType = KeyboardType.Decimal)

    override fun TextFieldBuffer.transformInput() {
        if (!asCharSequence().isDecimalInput(allowNegative)) revertAllChanges()
    }
}

internal fun CharSequence.isDecimalInput(allowNegative: Boolean): Boolean =
    if (allowNegative) SIGNED_DECIMAL_INPUT_REGEX.matches(this)
    else DECIMAL_INPUT_REGEX.matches(this)

private val DECIMAL_INPUT_REGEX = Regex("""\d*\.?\d*""")
private val SIGNED_DECIMAL_INPUT_REGEX = Regex("""-?\d*\.?\d*""")
