package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.position


import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer
import androidx.compose.foundation.text.input.maxLengthReject
import androidx.compose.foundation.text.input.then
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType

import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.TextInputWithButtonField
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.rememberSyncedTextFieldState
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/**
 * A coordinate, with a button to use a counter value instead. The field loses the focus when the button is clicked,
 * as a focused field doesn't display the updates of [value].
 *
 * @param allowNegative true to accept a leading minus sign, for coordinates relative to another position.
 */
@Composable
internal fun CoordinateField(
    value: String,
    label: String,
    onValueChanged: (String) -> Unit,
    onCounterClicked: () -> Unit,
    modifier: Modifier = Modifier,
    allowNegative: Boolean = false,
) {
    val focusManager = LocalFocusManager.current
    val interactionSource = remember { MutableInteractionSource() }
    val inputTransformation = remember(allowNegative) {
        val maxLength = if (allowNegative) COORDINATE_MAX_LENGTH + 1 else COORDINATE_MAX_LENGTH
        CoordinateInputTransformation(allowNegative).then(InputTransformation.maxLengthReject(maxLength))
    }

    TextInputWithButtonField(
        state = rememberSyncedTextFieldState(value, onValueChanged, interactionSource),
        label = label,
        buttonIcon = R.drawable.ic_append_counter,
        onButtonClick = {
            focusManager.clearFocus()
            onCounterClicked()
        },
        modifier = modifier,
        inputTransformation = inputTransformation,
        interactionSource = interactionSource,
    )
}

/**
 * Accepts only digits, preceded by a minus sign if [allowNegative]. A counter reference can't be edited, any input on
 * it replaces it with the typed digits, or clears it if the reference itself was modified.
 */
private class CoordinateInputTransformation(private val allowNegative: Boolean) : InputTransformation {

    override val keyboardOptions: KeyboardOptions =
        KeyboardOptions(keyboardType = KeyboardType.Number)

    override fun TextFieldBuffer.transformInput() {
        val original = originalText.toString()
        val text = asCharSequence().toString()

        val typed =
            if (!original.isCounterReference()) text
            else if (text.contains(original)) text.replaceFirst(original, "")
            else ""

        if (!typed.isValidCoordinate()) revertAllChanges()
        else if (typed != text) replace(0, length, typed)
    }

    private fun String.isValidCoordinate(): Boolean {
        val digits = if (allowNegative) removePrefix("-") else this
        return digits.all(Char::isDigit)
    }

    private fun String.isCounterReference(): Boolean =
        length > 2 && first() == '{' && last() == '}'
}

/** Enough digits for any screen size, and keeps the value in an Int. */
private const val COORDINATE_MAX_LENGTH = 5

@ComponentPreviews
@Composable
private fun CoordinateFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
            ) {
                CoordinateField(value = "540", label = "X", onValueChanged = {}, onCounterClicked = {})
                CoordinateField(
                    value = "-25",
                    label = "Y",
                    onValueChanged = {},
                    onCounterClicked = {},
                    allowNegative = true,
                )
                CoordinateField(value = "{offset}", label = "X", onValueChanged = {}, onCounterClicked = {})
            }
        }
    }
}
