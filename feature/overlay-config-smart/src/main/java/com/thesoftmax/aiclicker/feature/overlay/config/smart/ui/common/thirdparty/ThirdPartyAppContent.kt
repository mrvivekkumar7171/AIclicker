package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyAppStatus
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getTexts

/** The message exchanged with a third party app, with what is needed for this app to be used. */
@Composable
internal fun ThirdPartyAppContent(
    uiState: ThirdPartyAppUiState,
    onMessageChanged: (String) -> Unit,
    onPickMessageClicked: () -> Unit,
    onFixClicked: (ThirdPartyAppStatus) -> Unit,
    onCopyClicked: (String) -> Unit,
    onOpenAppClicked: (packageName: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
    ) {
        uiState.problem?.let { problem ->
            ThirdPartyStatusBanner(
                status = problem,
                appName = stringResource(uiState.nameRes),
                onFixClicked = { onFixClicked(problem) },
            )
        }

        ThirdPartyMessageField(
            message = uiState.message,
            onMessageChanged = onMessageChanged,
            label = stringResource(uiState.texts.messageLabelRes),
            rule = stringResource(uiState.texts.messageRuleRes),
            isError = uiState.messageError,
            canPickMessage = uiState.messageGroups.isNotEmpty(),
            onPickMessageClicked = onPickMessageClicked,
        )

        if (uiState.aiClickerAction != null) {
            AiClickerActionCard(
                stepsHtml = uiState.texts.actionStepsRes.map { stepRes -> stringResource(stepRes) },
                action = uiState.aiClickerAction,
                appName = stringResource(uiState.nameRes),
                onCopyClicked = { onCopyClicked(uiState.aiClickerAction) },
                onOpenAppClicked = uiState.installedPackage?.let { packageName -> { onOpenAppClicked(packageName) } },
            )
        }
    }
}

@ComponentPreviews
@Composable
private fun ThirdPartyAppContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ThirdPartyAppContent(
                uiState = previewThirdPartyAppUiState,
                onMessageChanged = {},
                onPickMessageClicked = {},
                onFixClicked = {},
                onCopyClicked = {},
                onOpenAppClicked = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}

internal val previewThirdPartyAppUiState = ThirdPartyAppUiState(
    app = ThirdPartyApp.MACRODROID,
    nameRes = ThirdPartyApp.MACRODROID.getTexts().nameRes,
    texts = ThirdPartyApp.MACRODROID.getTexts().reception,
    problem = ThirdPartyAppStatus.NotInstalled("com.example.app"),
    message = "door_open",
    messageError = false,
    messageGroups = emptyList(),
    aiClickerAction = "com.thesoftmax.aiclicker.event.door_open",
    installedPackage = null,
)
