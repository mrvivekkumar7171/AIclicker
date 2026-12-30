package com.thesoftmax.aiclicker.core.common.overlays.navigation

import android.content.res.Configuration

import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize

/**
 * The position of a menu window until the user moves it, see [MenuDestination.defaultMenuPosition].
 *
 * Computed again each time the size of the menu changes. The window is then kept inside [safeArea][getPosition].
 */
fun interface MenuDefaultPosition {

    /**
     * @param safeArea the area of the display not covered by the display cutout and the system bars, in pixels.
     * @param menuSize the size of the menu window, in pixels.
     * @param orientation the orientation of the display, one of the Configuration.ORIENTATION_* values.
     *
     * @return the position of the top left corner of the menu window, in pixels, in the display coordinates.
     */
    fun getPosition(safeArea: IntRect, menuSize: IntSize, orientation: Int): IntOffset

    companion object {

        /** Against the left edge, right above the vertical center. */
        val Left: MenuDefaultPosition = MenuDefaultPosition { safeArea, menuSize, _ ->
            IntOffset(
                x = safeArea.left,
                y = safeArea.center.y - menuSize.height,
            )
        }

        /**
         * In landscape, against the right edge and vertically centered: opposite to the item brief panel, which is on
         * the left. As [Left] in portrait.
         */
        val RightInLandscape: MenuDefaultPosition = MenuDefaultPosition { safeArea, menuSize, orientation ->
            if (orientation != Configuration.ORIENTATION_LANDSCAPE) {
                return@MenuDefaultPosition Left.getPosition(safeArea, menuSize, orientation)
            }

            IntOffset(
                x = safeArea.right - menuSize.width,
                y = safeArea.center.y - menuSize.height / 2,
            )
        }
    }
}
