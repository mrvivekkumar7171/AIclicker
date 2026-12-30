package com.thesoftmax.aiclicker.core.common.overlays.modifier

import androidx.compose.ui.Modifier

import com.thesoftmax.aiclicker.core.common.overlays.internal.window.splash.ForwardTouchesElement

/**
 * Forwards the gestures starting in the bounds of this element to the overlay window below the fullscreen one, at the
 * position of the gesture: the dialog window, the menu window, or the window of its ScreenOverlay. The whole gesture
 * is forwarded, as real touch events: the content below handles it as any other touch (ripple, long press, drag...).
 *
 * A gesture starting where no overlay window is displayed below is not forwarded, and is handled by the fullscreen
 * window. Touches can't be forwarded to other applications.
 *
 * Only usable in the content of a FullscreenDestination. If several elements are under the gesture, the last attached
 * one forwards it.
 *
 * @param onGestureEnd called at the end of each forwarded gesture, with true if it was completed (the last pointer was
 * released), false if it was cancelled.
 */
fun Modifier.forwardTouchesToWindowsBelow(onGestureEnd: (isCompleted: Boolean) -> Unit = {}): Modifier =
    this then ForwardTouchesElement(onGestureEnd)
