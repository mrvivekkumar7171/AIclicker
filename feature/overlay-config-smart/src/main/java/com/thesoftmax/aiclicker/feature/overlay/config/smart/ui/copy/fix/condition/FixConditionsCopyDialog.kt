package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.condition

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ScreenPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.KlickrTheme
import com.thesoftmax.aiclicker.core.common.overlays.navigation.DialogDestination
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.monitoring.MonitoredOverlayType
import com.thesoftmax.aiclicker.core.common.tutorial.ui.TutorialMonitoredDestination
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.MissingCopyReference
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.FixCopyDialog
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.FixCopyItemCard
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.selection.CounterSelectionDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.listKey

/**
 * Fixes the missing references of conditions being copied into the edited event. The event edition must be started
 * before pushing it. Push it over the copy dialog, as the user goes back to it if the fix is dismissed.
 *
 * The overlay windows are not restored after a process death, holding the callback in the destination is safe.
 *
 * @param conditionsToCopy the copied conditions.
 * @param onFixConfirmed called with the fixed copies once all references are valid, after closing the dialog.
 */
internal class FixConditionsCopyDestination(
    val conditionsToCopy: List<Condition>,
    val onFixConfirmed: (List<Condition>) -> Unit,
) : DialogDestination, TutorialMonitoredDestination {
    override val monitoredOverlayType: MonitoredOverlayType = MonitoredOverlayType.FIX_CONDITIONS_COPY
}

@Composable
internal fun FixConditionsCopyScreen(
    backStack: OverlayBackStack,
    destination: FixConditionsCopyDestination,
    viewModel: FixConditionsCopyViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val close: () -> Unit = { backStack.popUpTo(inclusive = true) { it === destination } }

    BackHandler(onBack = close)

    FixConditionsCopyDialog(
        uiState = uiState,
        onDismissClicked = dropUnlessResumed(block = close),
        onSaveClicked = dropUnlessResumed {
            if (uiState?.canBeCopied != true) return@dropUnlessResumed

            close()
            destination.onFixConfirmed(viewModel.getFixedConditionsToCopy())
        },
        onMissingReferenceClicked = { conditionId, reference ->
            when (reference) {
                is MissingCopyReference.CounterReference -> backStack.push(
                    CounterSelectionDestination(
                        onCounterSelected = { counterName -> viewModel.updateCounter(conditionId, reference, counterName) },
                    ),
                    displayOverCurrent = true,
                )

                // Conditions can only reference counters
                is MissingCopyReference.EventToggleReference,
                is MissingCopyReference.ScreenConditionReference -> Unit
            }
        },
    )
}

/** @param uiState the state of the dialog, null while it is loading. */
@Composable
internal fun FixConditionsCopyDialog(
    uiState: FixConditionsCopyUiState?,
    onDismissClicked: () -> Unit,
    onSaveClicked: () -> Unit,
    onMissingReferenceClicked: (conditionId: Identifier, reference: MissingCopyReference) -> Unit,
    modifier: Modifier = Modifier,
) {
    val itemTypeColor = KlickrTheme.colors.eventConditions

    FixCopyDialog(
        items = uiState?.items,
        canBeCopied = uiState?.canBeCopied == true,
        itemKey = { item -> item.id.listKey },
        onDismissClicked = onDismissClicked,
        onSaveClicked = onSaveClicked,
        modifier = modifier,
    ) { item ->
        FixCopyItemCard(
            icon = item.icon,
            name = item.name,
            missingReferences = item.missingReferences,
            itemTypeColor = itemTypeColor,
            onMissingReferenceClicked = { reference -> onMissingReferenceClicked(item.id, reference) },
            modifier = Modifier.animateItem(),
        )
    }
}

@ScreenPreviews
@Composable
private fun FixConditionsCopyDialogPreview() {
    KlickrTheme(dynamicColor = false) {
        FixConditionsCopyDialog(
            uiState = FixConditionsCopyUiState(
                items = listOf(
                    FixConditionCopyItem(
                        id = Identifier(id = 1L),
                        icon = R.drawable.ic_condition_image,
                        name = "Reward button",
                        missingReferences = emptyList(),
                    ),
                    FixConditionCopyItem(
                        id = Identifier(id = 2L),
                        icon = R.drawable.ic_action_change_counter,
                        name = "Enough victories",
                        missingReferences = listOf(MissingCopyReference.CounterReference(name = "Victories")),
                    ),
                ),
                canBeCopied = false,
            ),
            onDismissClicked = {},
            onSaveClicked = {},
            onMissingReferenceClicked = { _, _ -> },
        )
    }
}
