package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer
import androidx.compose.ui.text.input.KeyboardType

/** Rejects any user input that isn't only made of digits, and requests the number keyboard. */
fun InputTransformation.Companion.digits(): InputTransformation =
    DigitsInputTransformation

private data object DigitsInputTransformation : InputTransformation {

    override val keyboardOptions: KeyboardOptions =
        KeyboardOptions(keyboardType = KeyboardType.Number)

    override fun TextFieldBuffer.transformInput() {
        if (!asCharSequence().all(Char::isDigit)) revertAllChanges()
    }
}
