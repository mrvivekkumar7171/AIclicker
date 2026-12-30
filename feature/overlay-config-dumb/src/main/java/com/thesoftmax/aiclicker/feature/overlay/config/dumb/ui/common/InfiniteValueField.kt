package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.common

import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.maxLengthReject
import androidx.compose.foundation.text.input.then
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.TextInputWithButtonField
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.digits
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.R

/**
 * State of an [InfiniteValueField], a numeric value that can be set to infinite.
 *
 * @param value the text of the value.
 * @param isInError true if the value is not valid. An infinite value is never in error.
 * @param isInfinite true if the value is infinite.
 */
internal data class InfiniteValueUiState(
    val value: String,
    val isInError: Boolean,
    val isInfinite: Boolean,
)

/** A numeric field of at most [maxLength] digits, with a button toggling its infinite state. */
@Composable
internal fun InfiniteValueField(
    state: InfiniteValueUiState,
    label: String,
    maxLength: Int,
    onValueChanged: (String) -> Unit,
    onInfiniteClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TextInputWithButtonField(
        value = state.value,
        onValueChange = onValueChanged,
        label = label,
        buttonIcon = R.drawable.ic_infinite,
        onButtonClick = onInfiniteClicked,
        modifier = modifier,
        buttonChecked = state.isInfinite,
        isError = state.isInError,
        inputTransformation = InputTransformation.digits().then(InputTransformation.maxLengthReject(maxLength)),
    )
}

@ComponentPreviews
@Composable
private fun InfiniteValueFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            InfiniteValueField(
                state = InfiniteValueUiState(value = "10", isInError = false, isInfinite = true),
                label = "Repeat count",
                maxLength = 5,
                onValueChanged = {},
                onInfiniteClicked = {},
            )
        }
    }
}
