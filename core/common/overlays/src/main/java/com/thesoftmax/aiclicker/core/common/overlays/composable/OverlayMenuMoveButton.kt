package com.thesoftmax.aiclicker.core.common.overlays.composable

import android.view.MotionEvent

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInteropFilter

import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuButton
import com.thesoftmax.aiclicker.core.common.overlays.LocalOverlayMenuWindow
import com.thesoftmax.aiclicker.core.common.overlays.OverlayMenuWindow

/**
 * Drags the menu window it is displayed in. Hidden while the menu position is locked, as for the View based menus.
 *
 * Only usable in the content of a MenuDestination.
 *
 * @param enabled false to display the button as disabled, ignoring the drags.
 */
@Composable
fun OverlayMenuMoveButton(
    @DrawableRes icon: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val window = LocalOverlayMenuWindow.current
    if (window.isPositionLocked) return

    OverlayMenuButton(
        icon = icon,
        contentDescription = contentDescription,
        modifier = if (enabled) modifier.moveMenuWindowOnDrag(window) else modifier,
        enabled = enabled,
    )
}

/**
 * The pointer positions given by Compose are local to the window, and the window moves under the finger: use the raw
 * screen positions of the MotionEvents to compute the deltas instead.
 */
@OptIn(ExperimentalComposeUiApi::class)
@Composable
private fun Modifier.moveMenuWindowOnDrag(window: OverlayMenuWindow): Modifier {
    val lastRawPosition = remember { FloatArray(2) }

    return pointerInteropFilter { event ->
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                lastRawPosition[0] = event.rawX
                lastRawPosition[1] = event.rawY
                true
            }

            MotionEvent.ACTION_MOVE -> {
                val dx = (event.rawX - lastRawPosition[0]).toInt()
                val dy = (event.rawY - lastRawPosition[1]).toInt()
                if (dx != 0 || dy != 0) {
                    // Only consume the integer part, or slow drags would never move the window
                    lastRawPosition[0] += dx
                    lastRawPosition[1] += dy
                    window.moveBy(dx, dy)
                }
                true
            }

            else -> false
        }
    }
}
