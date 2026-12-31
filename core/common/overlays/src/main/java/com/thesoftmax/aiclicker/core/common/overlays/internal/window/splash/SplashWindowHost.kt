package com.thesoftmax.aiclicker.core.common.overlays.internal.window.splash

import android.content.Context
import android.graphics.PixelFormat
import android.view.WindowManager

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.runtime.Composable

import com.thesoftmax.aiclicker.core.common.overlays.internal.backstack.OverlayBackStackImpl
import com.thesoftmax.aiclicker.core.common.overlays.internal.backstack.OverlayEntry
import com.thesoftmax.aiclicker.core.common.overlays.internal.window.OVERLAY_WINDOW_TYPE
import com.thesoftmax.aiclicker.core.common.overlays.internal.window.OverlayContentProvider
import com.thesoftmax.aiclicker.core.common.overlays.internal.window.OverlayRootLayout
import com.thesoftmax.aiclicker.core.common.overlays.internal.window.OverlayWindowHost
import com.thesoftmax.aiclicker.core.common.overlays.internal.window.setLayoutInScreenOrigin

import kotlinx.coroutines.flow.StateFlow

/**
 * Fullscreen window displayed over all the other overlay windows, for the FullscreenDestination.
 *
 * Windows of the same type are stacked in their add order: OverlayWindowsController brings it back to the front when
 * another window is added while it exists.
 *
 * It intercepts all the touches, the content can forward some of them to the windows below with
 * [forwardTouchesToWindowsBelow]. As the menu window, it never takes the focus: the back gesture goes to the focused
 * window below, and the back key, filtered by the accessibility service, is given to the windows below if its entry
 * does not consume it.
 *
 * Positions in it are screen positions, cutout and system bars included.
 *
 * @param windowsBelow the windows the touches can be forwarded to, from the top-most to the bottom-most one.
 * @param onWindowRemoved called once the window is removed, after its exit animation if it is destroyed while shown.
 */
internal class SplashWindowHost(
    context: Context,
    backStack: OverlayBackStackImpl,
    content: OverlayContentProvider,
    displayOrientation: StateFlow<Int>,
    showDescriptions: StateFlow<Boolean>,
    windowsBelow: () -> List<OverlayTouchTarget>,
    private val onWindowRemoved: (SplashWindowHost) -> Unit,
) : OverlayWindowHost(context, backStack, content, displayOrientation, showDescriptions) {

    private val touchForwarder: TouchForwarder = TouchForwarder(windowsBelow)

    override val layoutParams: WindowManager.LayoutParams = WindowManager.LayoutParams(
        WindowManager.LayoutParams.MATCH_PARENT,
        WindowManager.LayoutParams.MATCH_PARENT,
        OVERLAY_WINDOW_TYPE,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN or
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
        PixelFormat.TRANSLUCENT,
    ).apply {
        setLayoutInScreenOrigin()
    }

    override fun createRootView(): OverlayRootLayout =
        TouchForwardingRootLayout(context, ::isInputEnabled, touchForwarder)

    override fun onAfterWindowRemoved() {
        onWindowRemoved(this)
    }

    @Composable
    override fun AnimatedVisibilityScope.WindowEntries(
        entries: List<OverlayEntry>,
        entryContent: @Composable AnimatedVisibilityScope.(OverlayEntry) -> Unit,
    ) {
        SplashEntries(entries, touchForwarder, entryContent)
    }
}


