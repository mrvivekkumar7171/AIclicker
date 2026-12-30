package com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.components.scroll.verticalScrollbar
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/**
 * Content of an alert dialog, laid out as the Material 3 AlertDialog: the [title], the scrollable [text] and the
 * buttons, aligned at the end.
 *
 * Only the content: the overlay dialog window draws the container of the alerts. Material AlertDialog can't be used
 * in the overlays, as it opens its own window, requiring an Activity.
 */
@Composable
fun AlertDialogContent(
    title: String,
    text: String,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: (@Composable () -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(AiClickerTheme.spacing.xl),
    buttonsTopPadding: Dp = AiClickerTheme.spacing.xl,
) {
    val scrollState = rememberScrollState()

    AlertDialogContent(
        title = title,
        confirmButton = confirmButton,
        modifier = modifier,
        dismissButton = dismissButton,
        contentPadding = contentPadding,
        buttonsTopPadding = buttonsTopPadding,
    ) {
        Text(
            text = text,
            modifier = Modifier
                .weight(1f, fill = false)
                .verticalScrollbar(
                    scrollState = scrollState,
                    color = MaterialTheme.colorScheme.outline,
                    endMargin = SCROLLBAR_END_MARGIN,
                )
                .verticalScroll(scrollState),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/**
 * Content of an alert dialog with a custom [content] between the [title] and the buttons, see the text based
 * [AlertDialogContent].
 */
@Composable
fun AlertDialogContent(
    title: String,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: (@Composable () -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(AiClickerTheme.spacing.xl),
    buttonsTopPadding: Dp = AiClickerTheme.spacing.xl,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(modifier = modifier.padding(contentPadding)) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )

        Spacer(Modifier.height(AiClickerTheme.spacing.l))

        CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurfaceVariant) {
            content()
        }

        Spacer(Modifier.height(buttonsTopPadding))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
        ) {
            if (dismissButton != null) {
                dismissButton()
                Spacer(Modifier.width(AiClickerTheme.spacing.s))
            }
            confirmButton()
        }
    }
}

/** Negative to keep the scrollbar in the padding of the dialog, away from the text. */
private val SCROLLBAR_END_MARGIN: Dp = (-12).dp

@ComponentPreviews
@Composable
private fun AlertDialogContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface(
            modifier = Modifier.width(320.dp),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
        ) {
            AlertDialogContent(
                title = "Warning",
                text = "Something went wrong while saving the scenario.",
                confirmButton = { TextButton(onClick = {}) { Text("Modify") } },
                dismissButton = { TextButton(onClick = {}) { Text("Cancel") } },
            )
        }
    }
}
