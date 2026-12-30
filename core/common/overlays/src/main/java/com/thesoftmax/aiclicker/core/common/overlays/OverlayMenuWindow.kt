package com.thesoftmax.aiclicker.core.common.overlays

import androidx.compose.runtime.staticCompositionLocalOf

/** Gives the menus control over the window they are displayed in. */
interface OverlayMenuWindow {
    /** Move the window. Must be done on the window, as it wraps its content: an offset modifier would be clipped. */
    fun moveBy(dx: Int, dy: Int)

    /** True while the position is locked by OverlayMenuPositionDataSource.lockPosition: the window can't be moved. */
    val isPositionLocked: Boolean
}

val LocalOverlayMenuWindow = staticCompositionLocalOf<OverlayMenuWindow> {
    error("No OverlayMenuWindow provided: the composable is not displayed in a menu window")
}
