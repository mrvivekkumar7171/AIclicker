package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyAppStatus
import com.thesoftmax.aiclicker.core.domain.model.action.intent.IntentExtra
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty.ThirdPartyAppContent
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty.previewThirdPartyAppUiState

/** The content of the [IntentDialog] for a message sent to a third party app. */
@Composable
internal fun ThirdPartyAppIntentContent(
    uiState: IntentContentUiState.App,
    onMessageChanged: (String) -> Unit,
    onPickMessageClicked: () -> Unit,
    onFixClicked: (ThirdPartyAppStatus) -> Unit,
    onCopyClicked: (String) -> Unit,
    onOpenAppClicked: (packageName: String) -> Unit,
    onExtraClicked: (IntentExtra<out Any>) -> Unit,
    onAddExtraClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
    ) {
        ThirdPartyAppContent(
            uiState = uiState.app,
            onMessageChanged = onMessageChanged,
            onPickMessageClicked = onPickMessageClicked,
            onFixClicked = onFixClicked,
            onCopyClicked = onCopyClicked,
            onOpenAppClicked = onOpenAppClicked,
        )

        IntentExtrasCard(
            extras = uiState.extras,
            onExtraClicked = onExtraClicked,
            onAddExtraClicked = onAddExtraClicked,
            description = uiState.app.texts.extrasDescriptionRes?.let { stringResource(it) },
        )
    }
}

@ComponentPreviews
@Composable
private fun ThirdPartyAppIntentContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ThirdPartyAppIntentContent(
                uiState = IntentContentUiState.App(
                    app = previewThirdPartyAppUiState,
                    extras = listOf(previewIntentExtraItem),
                ),
                onMessageChanged = {},
                onPickMessageClicked = {},
                onFixClicked = {},
                onCopyClicked = {},
                onOpenAppClicked = {},
                onExtraClicked = {},
                onAddExtraClicked = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
