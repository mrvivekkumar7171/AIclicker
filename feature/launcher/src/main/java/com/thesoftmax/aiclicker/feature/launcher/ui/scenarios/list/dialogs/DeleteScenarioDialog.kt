package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.dialogs

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.feature.launcher.R
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme

/** Ask the user to confirm the deletion of the scenario named [scenarioName]. */
@Composable
internal fun DeleteScenarioDialog(
    scenarioName: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = modifier,
        title = { Text(stringResource(R.string.dialog_title_delete_scenario)) },
        text = { Text(stringResource(R.string.message_delete_scenario, scenarioName)) },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text(stringResource(android.R.string.ok)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(android.R.string.cancel)) }
        },
    )
}

@ComponentPreviews
@Composable
private fun DeleteScenarioDialogPreview() {
    AiClickerTheme(dynamicColor = false) {
        DeleteScenarioDialog(scenarioName = "My cool scenario", onConfirm = {}, onDismiss = {})
    }
}
