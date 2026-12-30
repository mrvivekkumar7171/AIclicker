package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.copy

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed

import com.thesoftmax.aiclicker.feature.launcher.R
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.common.ScenarioNameDialog

/**
 * Copies a scenario, letting the user choose the name of the copy.
 *
 * @param onDismiss closes the dialog. Called by the user, or once the scenario is copied.
 */
@Composable
fun ScenarioCopyScreen(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ScenarioCopyViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val currentOnDismiss by rememberUpdatedState(onDismiss)

    LaunchedEffect(uiState.isCopied) {
        if (uiState.isCopied) currentOnDismiss()
    }

    ScenarioNameDialog(
        title = stringResource(R.string.dialog_title_copy_scenario),
        name = uiState.name,
        nameError = uiState.nameError,
        confirmEnabled = uiState.canBeSaved,
        onNameChanged = viewModel::setName,
        onConfirmClicked = viewModel::copyScenario,
        onCancelClicked = dropUnlessResumed(block = onDismiss),
        modifier = modifier,
    )
}
