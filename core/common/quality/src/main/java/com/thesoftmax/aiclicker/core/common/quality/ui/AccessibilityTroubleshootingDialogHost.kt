package com.thesoftmax.aiclicker.core.common.quality.ui

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed

import com.thesoftmax.aiclicker.core.base.extensions.safeStartWebBrowserActivity
import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.ActionDialogContent
import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.AlertDialogWindow
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.quality.R

/**
 * Displays the dialog of the troubleshooting flow started with the QualityRepository.
 * Must be in the content of all activities starting such a flow.
 */
@Composable
fun AccessibilityTroubleshootingDialogHost() {
    AccessibilityTroubleshootingDialogs(viewModel = hiltViewModel())
}

@Composable
private fun AccessibilityTroubleshootingDialogs(viewModel: AccessibilityTroubleshootingViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    when (uiState) {
        AccessibilityTroubleshootingUiState.Hidden -> Unit

        AccessibilityTroubleshootingUiState.Visible -> AlertDialogWindow(onDismissRequest = viewModel::onDialogClosed) {
            AccessibilityTroubleshootingDialog(
                onOpenWebsiteClicked = dropUnlessResumed { context.safeStartWebBrowserActivity(DONT_KILL_MY_APP_URL) },
                onUnderstoodClicked = dropUnlessResumed(block = viewModel::onDialogClosed),
            )
        }
    }
}

@Composable
private fun AccessibilityTroubleshootingDialog(
    onOpenWebsiteClicked: () -> Unit,
    onUnderstoodClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ActionDialogContent(
        title = stringResource(R.string.dialog_title_permission_issue),
        text = stringResource(R.string.message_accessibility_issues),
        primaryButtonText = stringResource(R.string.button_open_dont_kill_my_app),
        onPrimaryButtonClicked = onOpenWebsiteClicked,
        secondaryButtonText = stringResource(R.string.button_understood),
        onSecondaryButtonClicked = onUnderstoodClicked,
        pinnedTitle = true,
        modifier = modifier,
    )
}

@ComponentPreviews
@Composable
private fun AccessibilityTroubleshootingDialogPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            AccessibilityTroubleshootingDialog(
                onOpenWebsiteClicked = {},
                onUnderstoodClicked = {},
            )
        }
    }
}

private const val DONT_KILL_MY_APP_URL = "https://dontkillmyapp.com?app=AI%20Clicker"
