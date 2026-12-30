package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.component

import android.content.ComponentName

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel

import com.thesoftmax.aiclicker.core.common.overlays.navigation.DialogDestination
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.monitoring.MonitoredOverlayType
import com.thesoftmax.aiclicker.core.common.tutorial.ui.TutorialMonitoredDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.applications.ApplicationSelectionDialog
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.applications.ApplicationSelectionViewModel

/**
 * Selects an activity visible on the Android launcher. Push it over the current dialog, as the user goes back to it
 * right after the selection.
 *
 * The overlay windows are not restored after a process death, holding the callback in the destination is safe.
 *
 * @param onComponentSelected called with the component name of the selected activity, before closing the dialog.
 */
internal class ComponentSelectionDestination(
    val onComponentSelected: (ComponentName) -> Unit,
) : DialogDestination, TutorialMonitoredDestination {
    override val monitoredOverlayType: MonitoredOverlayType = MonitoredOverlayType.COMPONENT_SELECTION
}

@Composable
internal fun ComponentSelectionScreen(
    backStack: OverlayBackStack,
    destination: ComponentSelectionDestination,
    viewModel: ApplicationSelectionViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val close: () -> Unit = { backStack.popUpTo(inclusive = true) { it === destination } }

    BackHandler(onBack = close)

    ApplicationSelectionDialog(
        title = stringResource(R.string.dialog_title_intent_component_name),
        uiState = uiState,
        onDismissClicked = dropUnlessResumed(block = close),
        onApplicationClicked = { componentName ->
            destination.onComponentSelected(componentName)
            close()
        },
    )
}
