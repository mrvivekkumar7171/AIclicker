package com.thesoftmax.aiclicker.core.common.overlays.internal.window

import android.annotation.SuppressLint
import android.content.Context
import android.view.MotionEvent
import android.widget.FrameLayout

/**
 * Root view of the overlay windows, dropping the touches while [isInputEnabled] is false: the content must not be
 * clicked during its show and hide animations.
 *
 * A gesture is accepted or dropped as a whole, from its first event. A gesture still in progress when the input is
 * disabled is cancelled for the content, and the rest of it is dropped: a click is never completed in a content that
 * started to hide.
 *
 * Dropped touches are consumed: the window is touchable, they must not reach the content below it.
 */
@SuppressLint("ViewConstructor") // Only created from code
internal open class OverlayRootLayout(
    context: Context,
    private val isInputEnabled: () -> Boolean,
) : FrameLayout(context) {

    private var isGestureAccepted: Boolean = false

    final override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        if (event.actionMasked == MotionEvent.ACTION_DOWN) {
            isGestureAccepted = isInputEnabled()
        } else if (isGestureAccepted && !isInputEnabled()) {
            isGestureAccepted = false
            val cancel = MotionEvent.obtain(event).apply { action = MotionEvent.ACTION_CANCEL }
            dispatchAcceptedTouchEvent(cancel)
            cancel.recycle()
        }

        return if (isGestureAccepted) dispatchAcceptedTouchEvent(event) else true
    }

    /** The touch events of the accepted gestures. */
    protected open fun dispatchAcceptedTouchEvent(event: MotionEvent): Boolean =
        super.dispatchTouchEvent(event)
}
