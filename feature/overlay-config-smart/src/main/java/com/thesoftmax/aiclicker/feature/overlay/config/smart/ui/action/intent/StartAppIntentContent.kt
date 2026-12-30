package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.SelectorField
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.applications.ApplicationIcon

/** The content of the [IntentDialog] for an intent starting an application. */
@Composable
internal fun StartAppIntentContent(
    uiState: IntentContentUiState.StartApp,
    onApplicationClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ContentCard(modifier = modifier.fillMaxWidth()) {
        val application = uiState.application
        if (application == null) {
            SelectorField(
                title = stringResource(R.string.field_application_selection_title),
                onClick = onApplicationClicked,
                description = FieldDescription.Single(stringResource(R.string.field_application_selection_desc)),
                isError = uiState.applicationError,
            )
        } else {
            SelectorField(
                title = application.name,
                onClick = onApplicationClicked,
                description = FieldDescription.Single(application.componentName.packageName),
                icon = { ApplicationIcon(application.icon) },
            )
        }
    }
}

@ComponentPreviews
@Composable
private fun StartAppIntentContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            StartAppIntentContent(
                uiState = IntentContentUiState.StartApp(application = null, applicationError = true),
                onApplicationClicked = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
