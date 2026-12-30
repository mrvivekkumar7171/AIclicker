package com.thesoftmax.aiclicker.core.common.overlays.internal.window.dialog

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.view.KeyEvent
import android.window.OnBackInvokedCallback
import android.window.OnBackInvokedDispatcher

import com.thesoftmax.aiclicker.core.common.overlays.internal.window.OverlayRootLayout

/**
 * Receives the back gesture delivered to the window.
 * The back keys filtered by the accessibility service never reach it, so there is no double handling.
 */
@SuppressLint("ViewConstructor") // Only created from code
internal class BackGestureRootWindowLayout(
    context: Context,
    isInputEnabled: () -> Boolean,
    private val onBack: () -> Unit,
) : OverlayRootLayout(context, isInputEnabled) {

    private val onBackInvokedCallback: Any? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) OnBackInvokedCallback { onBack() }
        else null

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            findOnBackInvokedDispatcher()?.registerOnBackInvokedCallback(
                OnBackInvokedDispatcher.PRIORITY_DEFAULT,
                onBackInvokedCallback as OnBackInvokedCallback,
            )
        }
    }

    override fun onDetachedFromWindow() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            findOnBackInvokedDispatcher()?.unregisterOnBackInvokedCallback(
                onBackInvokedCallback as OnBackInvokedCallback,
            )
        }
        super.onDetachedFromWindow()
    }

    /** Without predictive back, the gesture is synthesized as a back key event, dispatched to the focused window. */
    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if (super.dispatchKeyEvent(event)) return true
        if (event.keyCode != KeyEvent.KEYCODE_BACK) return false

        if (event.action == KeyEvent.ACTION_UP && !event.isCanceled) onBack()
        return true
    }
}