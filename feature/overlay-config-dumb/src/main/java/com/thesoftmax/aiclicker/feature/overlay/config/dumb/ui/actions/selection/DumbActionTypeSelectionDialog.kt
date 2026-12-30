package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.selection

import androidx.activity.compose.BackHandler
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.dropUnlessResumed

import com.thesoftmax.aiclicker.core.common.designsystem.components.dialogs.ChoiceDialog
import com.thesoftmax.aiclicker.core.common.designsystem.components.lists.ChoiceListItem
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ScreenPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.overlays.navigation.DialogDestination
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.R

/**
 * Selects the type of a new dumb action, or the copy of an existing one. Push it over the current dialog or menu.
 *
 * The overlay windows are not restored after a process death, holding the callbacks in the destination is safe.
 * Both are called once the dialog is closed: they can navigate to the next destination.
 *
 * @param onTypeSelected called with the selected type.
 * @param onCopySelected called when the copy is selected. Null to not propose the copy.
 */
internal class DumbActionTypeSelectionDestination(
    val onTypeSelected: (DumbActionType) -> Unit,
    val onCopySelected: (() -> Unit)? = null,
) : DialogDestination

@Composable
internal fun DumbActionTypeSelectionScreen(
    backStack: OverlayBackStack,
    destination: DumbActionTypeSelectionDestination,
) {
    val close: () -> Unit = { backStack.popUpTo(inclusive = true) { it === destination } }

    BackHandler(onBack = close)

    DumbActionTypeSelectionDialog(
        isCopyVisible = destination.onCopySelected != null,
        onDismissClicked = dropUnlessResumed(block = close),
        onCopyClicked = {
            close()
            destination.onCopySelected?.invoke()
        },
        onTypeClicked = { type ->
            close()
            destination.onTypeSelected(type)
        },
    )
}

@Composable
internal fun DumbActionTypeSelectionDialog(
    isCopyVisible: Boolean,
    onDismissClicked: () -> Unit,
    onCopyClicked: () -> Unit,
    onTypeClicked: (DumbActionType) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Null is the copy choice
    val choices: List<DumbActionType?> =
        if (isCopyVisible) listOf(null) + DumbActionType.entries
        else DumbActionType.entries

    ChoiceDialog(
        title = stringResource(R.string.dialog_overlay_title_dumb_action_type),
        choices = choices,
        onDismissClick = onDismissClicked,
        modifier = modifier,
    ) { type ->
        ChoiceListItem(
            title = stringResource(type?.title ?: R.string.item_title_dumb_action_copy),
            description = stringResource(type?.description ?: R.string.item_desc_dumb_action_copy),
            onClick =
                if (type == null) dropUnlessResumed(block = onCopyClicked)
                else dropUnlessResumed { onTypeClicked(type) },
            icon = { Icon(painterResource(type?.icon ?: R.drawable.ds_ic_copy), contentDescription = null) },
        )
    }
}

@ScreenPreviews
@Composable
private fun DumbActionTypeSelectionDialogPreview() {
    AiClickerTheme(dynamicColor = false) {
        DumbActionTypeSelectionDialog(
            isCopyVisible = true,
            onDismissClicked = {},
            onCopyClicked = {},
            onTypeClicked = {},
        )
    }
}
