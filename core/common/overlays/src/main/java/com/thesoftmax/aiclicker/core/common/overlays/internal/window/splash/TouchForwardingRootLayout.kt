package com.thesoftmax.aiclicker.core.common.overlays.internal.window.splash

import android.annotation.SuppressLint
import android.content.Context
import android.view.MotionEvent

import com.thesoftmax.aiclicker.core.common.overlays.internal.window.OverlayRootLayout

/** Gives the accepted touch events to the [TouchForwarder] before the content. */
@SuppressLint("ViewConstructor") // Only created from code
internal class TouchForwardingRootLayout(
    context: Context,
    isInputEnabled: () -> Boolean,
    private val touchForwarder: TouchForwarder,
) : OverlayRootLayout(context, isInputEnabled) {

    override fun dispatchAcceptedTouchEvent(event: MotionEvent): Boolean =
        touchForwarder.onTouchEvent(event) || super.dispatchAcceptedTouchEvent(event)
}