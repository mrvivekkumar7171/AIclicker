package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.areaselector

import android.graphics.Rect

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.toAndroidRect
import androidx.compose.ui.graphics.toComposeRect
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.roundToIntRect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel

import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuButton
import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuButtonColumn
import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuSurface
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.overlays.LocalOverlayMenuWindow
import com.thesoftmax.aiclicker.core.common.overlays.OverlayMenuWindow
import com.thesoftmax.aiclicker.core.common.overlays.composable.OverlayMenuMoveButton
import com.thesoftmax.aiclicker.core.common.overlays.navigation.MenuDestination
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.ui.composable.selector.AreaSelectorScreenOverlay
import com.thesoftmax.aiclicker.core.ui.composable.selector.rememberAreaSelectorState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/**
 * Selects the detection area of the edited screen condition. The condition edition must be started before pushing it.
 *
 * The overlay windows are not restored after a process death, holding [onAreaSelected] in the destination is safe.
 *
 * @param onAreaSelected called with the selected area, in screen positions, before closing the menu.
 */
internal class ConditionAreaSelectorDestination(
    val onAreaSelected: (Rect) -> Unit,
) : MenuDestination {
    override val menuPositionKey: String = "SmartConditionAreaSelector"
}

@Composable
internal fun ConditionAreaSelectorScreen(
    backStack: OverlayBackStack,
    destination: ConditionAreaSelectorDestination,
    viewModel: ConditionAreaSelectorViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var isSelectorVisible by rememberSaveable { mutableStateOf(true) }

    val close: () -> Unit = { backStack.popUpTo(inclusive = true) { it === destination } }
    val selectorState = uiState?.let { state ->
        rememberAreaSelectorState(
            initialArea = state.initialArea.toComposeRect(),
            minimalSize = Size(state.minimalArea.width().toFloat(), state.minimalArea.height().toFloat()),
        )
    }

    ConditionAreaSelectorMenu(
        isConfirmEnabled = selectorState != null,
        isSelectorVisible = isSelectorVisible,
        onConfirmClicked = dropUnlessResumed {
            selectorState?.let { destination.onAreaSelected(it.selectedArea.roundToIntRect().toAndroidRect()) }
            close()
        },
        onCancelClicked = dropUnlessResumed(block = close),
        onToggleSelectorVisibilityClicked = { isSelectorVisible = !isSelectorVisible },
    )

    selectorState?.let { state ->
        AreaSelectorScreenOverlay(state = state, visible = isSelectorVisible)
    }
}

@Composable
internal fun ConditionAreaSelectorMenu(
    isConfirmEnabled: Boolean,
    isSelectorVisible: Boolean,
    onConfirmClicked: () -> Unit,
    onCancelClicked: () -> Unit,
    onToggleSelectorVisibilityClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OverlayMenuSurface(modifier = modifier) {
        OverlayMenuButtonColumn {
            OverlayMenuButton(
                icon = R.drawable.ds_ic_confirm,
                contentDescription = stringResource(R.string.content_desc_confirm),
                enabled = isConfirmEnabled,
                onClick = onConfirmClicked,
            )
            OverlayMenuButton(
                icon = R.drawable.ds_ic_cancel,
                contentDescription = stringResource(R.string.content_desc_go_back),
                onClick = onCancelClicked,
            )
            OverlayMenuButton(
                icon = if (isSelectorVisible) R.drawable.ds_ic_visible_on else R.drawable.ds_ic_visible_off,
                contentDescription = stringResource(R.string.content_desc_toggle_overlay_visibility),
                onClick = onToggleSelectorVisibilityClicked,
            )
            OverlayMenuMoveButton(
                icon = R.drawable.ds_ic_move,
                contentDescription = stringResource(R.string.content_desc_move_menu),
            )
        }
    }
}


@ComponentPreviews
@Composable
private fun ConditionAreaSelectorMenuPreview() {
    val previewWindow = object : OverlayMenuWindow {
        override fun moveBy(dx: Int, dy: Int) = Unit
        override val isPositionLocked: Boolean = false
    }

    AiClickerTheme(dynamicColor = false) {
        CompositionLocalProvider(LocalOverlayMenuWindow provides previewWindow) {
            ConditionAreaSelectorMenu(
                isConfirmEnabled = true,
                isSelectorVisible = true,
                onConfirmClicked = {},
                onCancelClicked = {},
                onToggleSelectorVisibilityClicked = {},
            )
        }
    }
}
