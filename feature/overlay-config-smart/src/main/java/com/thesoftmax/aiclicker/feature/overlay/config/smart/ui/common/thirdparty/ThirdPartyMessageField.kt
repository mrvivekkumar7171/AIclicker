package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.TextInputWithButtonField
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/**
 * The message exchanged with a third party app.
 * The field loses the focus when the picker is opened, as a focused field doesn't display the updates of [message].
 *
 * @param canPickMessage false if there is no message to pick from, it can only be typed.
 */
@Composable
internal fun ThirdPartyMessageField(
    message: String,
    onMessageChanged: (String) -> Unit,
    label: String,
    rule: String,
    isError: Boolean,
    canPickMessage: Boolean,
    onPickMessageClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current

    TextInputWithButtonField(
        value = message,
        onValueChange = onMessageChanged,
        label = label,
        buttonIcon = R.drawable.ds_ic_search,
        onButtonClick = {
            focusManager.clearFocus()
            onPickMessageClicked()
        },
        modifier = modifier,
        buttonContentDescription = stringResource(R.string.content_desc_third_party_message_picker),
        buttonEnabled = canPickMessage,
        isError = isError,
        helperText = rule,
    )
}

@ComponentPreviews
@Composable
private fun ThirdPartyMessageFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                ThirdPartyMessageField(
                    message = "Morning routine",
                    onMessageChanged = {},
                    label = "Task",
                    rule = "The name of the task in Tasker",
                    isError = false,
                    canPickMessage = true,
                    onPickMessageClicked = {},
                )
                ThirdPartyMessageField(
                    message = "door open",
                    onMessageChanged = {},
                    label = "Event name",
                    rule = "Letters, digits and _ only",
                    isError = true,
                    canPickMessage = false,
                    onPickMessageClicked = {},
                )
            }
        }
    }
}
