package com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.components.scroll.verticalScrollbar
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/**
 * Content of a dialog asking the user to act: the centered [title] above a divider, the centered [text], and two full
 * width stacked buttons, the filled primary one above the outlined secondary one.
 *
 * Only the content: the caller provides the container of the dialog.
 *
 * @param pinnedTitle true to keep the title visible when the content scrolls, false to scroll it with the content.
 */
@Composable
fun ActionDialogContent(
    title: String,
    text: String,
    primaryButtonText: String,
    onPrimaryButtonClicked: () -> Unit,
    secondaryButtonText: String,
    onSecondaryButtonClicked: () -> Unit,
    modifier: Modifier = Modifier,
    pinnedTitle: Boolean = false,
) {
    val scrollState = rememberScrollState()
    val scrollModifier = Modifier
        .verticalScrollbar(scrollState, MaterialTheme.colorScheme.outline, SCROLLBAR_VERTICAL_INSET)
        .verticalScroll(scrollState)

    Column(modifier = if (pinnedTitle) modifier else modifier.then(scrollModifier)) {
        Text(
            text = title,
            modifier = Modifier
                .fillMaxWidth()
                .padding(AiClickerTheme.spacing.l),
            style = AiClickerTheme.typography.topBarTitle,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
        )

        HorizontalDivider()

        Column(
            modifier = if (pinnedTitle) Modifier.weight(1f, fill = false).then(scrollModifier) else Modifier,
        ) {
            Text(
                text = text,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = AiClickerTheme.spacing.l,
                        top = AiClickerTheme.spacing.m + AiClickerTheme.spacing.s,
                        end = AiClickerTheme.spacing.l,
                        bottom = AiClickerTheme.spacing.m,
                    ),
                style = AiClickerTheme.typography.listItemDescription.copy(lineBreak = LineBreak.Paragraph),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
            )

            Button(
                onClick = onPrimaryButtonClicked,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = AiClickerTheme.spacing.xxl,
                        top = AiClickerTheme.spacing.l,
                        end = AiClickerTheme.spacing.xxl,
                        bottom = AiClickerTheme.spacing.s,
                    ),
            ) {
                Text(text = primaryButtonText)
            }

            OutlinedButton(
                onClick = onSecondaryButtonClicked,
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary),
                border = BorderStroke(OUTLINED_BUTTON_BORDER_WIDTH, MaterialTheme.colorScheme.outline),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = AiClickerTheme.spacing.xxl,
                        end = AiClickerTheme.spacing.xxl,
                        bottom = AiClickerTheme.spacing.m,
                    ),
            ) {
                Text(text = secondaryButtonText)
            }
        }
    }
}

private val OUTLINED_BUTTON_BORDER_WIDTH = 1.dp
private val SCROLLBAR_VERTICAL_INSET = 16.dp

@ComponentPreviews
@Composable
private fun ActionDialogContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface(
            modifier = Modifier.width(320.dp),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
        ) {
            ActionDialogContent(
                title = "Permission required",
                text = "This permission is required to display the controls over the other applications.",
                primaryButtonText = "Request",
                onPrimaryButtonClicked = {},
                secondaryButtonText = "Deny",
                onSecondaryButtonClicked = {},
            )
        }
    }
}
