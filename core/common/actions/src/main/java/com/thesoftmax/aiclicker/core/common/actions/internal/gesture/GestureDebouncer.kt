package com.thesoftmax.aiclicker.core.common.actions.internal.gesture

internal class GestureDebouncer(private val gestureMinDelayMs: Long) {

    private var lastUnblockTimeMs = System.currentTimeMillis()

    fun shouldTrigger(): Boolean {
        val currentTime = System.currentTimeMillis()
        if (currentTime >= (lastUnblockTimeMs + gestureMinDelayMs)) {
            lastUnblockTimeMs = currentTime
            return true
        }

        return false
    }
}