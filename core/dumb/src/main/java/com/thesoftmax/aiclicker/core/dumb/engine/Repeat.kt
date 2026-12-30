package com.thesoftmax.aiclicker.core.dumb.engine

import com.thesoftmax.aiclicker.core.dumb.domain.model.Repeatable
import com.thesoftmax.aiclicker.core.dumb.domain.model.RepeatableWithDelay
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

internal suspend fun Repeatable.repeat(action: suspend () -> Unit): Unit =
    when {
        isRepeatInfinite -> while (true) {
            action()
            delayNextActionIfNeeded()
        }
        repeatCount > 0 -> repeat(repeatCount) {
            action()
            delayNextActionIfNeeded()
        }
        else -> Unit
    }

private suspend fun Repeatable.delayNextActionIfNeeded() {
    if (this !is RepeatableWithDelay) return
    if (repeatDelayMs == 0L) return

    delay(repeatDelayMs.milliseconds)
}
