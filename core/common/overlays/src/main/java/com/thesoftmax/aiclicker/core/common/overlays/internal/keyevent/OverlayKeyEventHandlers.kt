package com.thesoftmax.aiclicker.core.common.overlays.internal.keyevent

import android.view.KeyEvent

import androidx.compose.runtime.staticCompositionLocalOf

import com.thesoftmax.aiclicker.core.common.overlays.composable.OverlayKeyEventHandler

internal val LocalOverlayKeyEventHandlers = staticCompositionLocalOf<OverlayKeyEventHandlers> {
    error("No OverlayKeyEventHandlers provided: the composable is not displayed in an overlay window")
}

/** The [OverlayKeyEventHandler]s of a back stack entry. */
internal class OverlayKeyEventHandlers {

    private val handlers: MutableList<Handler> = mutableListOf()

    fun add(handler: Handler) {
        handlers.add(handler)
    }

    fun remove(handler: Handler) {
        handlers.remove(handler)
    }

    /**
     * Offer the first event of a key press to the handlers, from the most recently added one.
     *
     * @return the handler consuming the key press, to give the rest of it to, or null if none did. Once removed, the
     * handler no longer receives the events.
     */
    fun dispatchKeyPress(down: KeyEvent): ((KeyEvent) -> Unit)? {
        // Copy: a handler can be removed while handling the event
        val handler = handlers.toList().asReversed().firstOrNull { it.isEnabled && it.onKeyEvent(down) }
            ?: return null

        return { event -> if (handler in handlers) handler.onKeyEvent(event) }
    }

    class Handler(val onKeyEvent: (KeyEvent) -> Boolean) {
        var isEnabled: Boolean = true
    }
}
