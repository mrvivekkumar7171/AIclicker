package com.thesoftmax.aiclicker.core.ui.internal.starter

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuButton
import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuButtonColumn
import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuSurface
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.overlays.LocalOverlayMenuWindow
import com.thesoftmax.aiclicker.core.common.overlays.OverlayMenuWindow
import com.thesoftmax.aiclicker.core.common.overlays.composable.OverlayMenuMoveButton
import com.thesoftmax.aiclicker.core.ui.R

@Composable
internal fun ActivityStarterMenu(
    onBackClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OverlayMenuSurface(modifier = modifier) {
        OverlayMenuButtonColumn {
            OverlayMenuButton(
                icon = R.drawable.ds_ic_back,
                contentDescription = stringResource(R.string.content_desc_go_back),
                onClick = onBackClicked,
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
private fun ActivityStarterMenuPreview() {
    val previewWindow = object : OverlayMenuWindow {
        override fun moveBy(dx: Int, dy: Int) = Unit
        override val isPositionLocked: Boolean = false
    }

    AiClickerTheme(dynamicColor = false) {
        CompositionLocalProvider(LocalOverlayMenuWindow provides previewWindow) {
            ActivityStarterMenu(onBackClicked = {})
        }
    }
}
