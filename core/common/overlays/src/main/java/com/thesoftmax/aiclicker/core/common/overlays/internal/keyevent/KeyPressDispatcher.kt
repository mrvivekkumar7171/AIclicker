package com.thesoftmax.aiclicker.core.common.overlays.internal.keyevent

import android.view.KeyEvent

/**
 * Gives all the events of a key press to the consumer of its first [KeyEvent.ACTION_DOWN].
 *
 * The accessibility service must return the same value for all the events of a key press: if the down event was not
 * consumed, the application below expects the up event.
 *
 * @param dispatchKeyPress offers the first event of a key press, and returns the consumer of the rest of it, or null
 * if it was not consumed.
 */
internal class KeyPressDispatcher(
    private val dispatchKeyPress: (down: KeyEvent) -> ((KeyEvent) -> Unit)?,
) {

    /** The consumer of the key presses in progress, by key code. */
    private val consumers: MutableMap<Int, (KeyEvent) -> Unit> = mutableMapOf()

    /** @return true if the event was consumed. */
    fun dispatch(event: KeyEvent): Boolean =
        when (event.action) {
            KeyEvent.ACTION_DOWN ->
                if (event.repeatCount == 0) onKeyPressStart(event)
                else consumers[event.keyCode].consume(event)

            KeyEvent.ACTION_UP -> consumers.remove(event.keyCode).consume(event)
            else -> false
        }

    fun clear() {
        consumers.clear()
    }

    private fun onKeyPressStart(event: KeyEvent): Boolean {
        val consumer = dispatchKeyPress(event)
        if (consumer == null) consumers.remove(event.keyCode)
        else consumers[event.keyCode] = consumer

        return consumer != null
    }

    private fun ((KeyEvent) -> Unit)?.consume(event: KeyEvent): Boolean {
        this ?: return false
        invoke(event)
        return true
    }
}
