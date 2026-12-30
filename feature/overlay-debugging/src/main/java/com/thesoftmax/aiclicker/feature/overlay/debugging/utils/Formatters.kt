package com.thesoftmax.aiclicker.feature.overlay.debugging.utils

import java.math.BigDecimal
import kotlin.time.Duration.Companion.milliseconds


internal fun Long.formatDebugDuration(): String {
    if (this < 1) return "< 1ms"

    val duration = milliseconds
    var value = ""

    if (duration.inWholeMinutes % 60 > 0) {
        value += "${duration.inWholeMinutes % 60}m "
    }

    val secondsText = "${duration.inWholeSeconds % 60}"

    val milliseconds = duration.inWholeMilliseconds % 1000
    val millisecondsText = when {
        milliseconds == 0L -> "000"
        milliseconds < 10L -> "00$milliseconds"
        milliseconds < 100L -> "0$milliseconds"
        else -> "$milliseconds"
    }
    value += "${secondsText}.${millisecondsText}s"

    return value
}

internal fun Long.formatDebugTimelineTimestamp(): String {
    val duration = milliseconds
    var value = ""

    value += "${duration.inWholeHours}:".padStart(3, '0')
    value += "${duration.inWholeMinutes % 60}:".padStart(3, '0')
    value += "${duration.inWholeSeconds % 60}.".padStart(3, '0')
    value += "${duration.inWholeMilliseconds % 1000}".padStart(3, '0')

    return value.trim()
}

/** Displays a double without its trailing zeros, and without the scientific notation. */
internal fun Double.toNaturalDisplayString(): String {
    if (!isFinite()) return toString()
    return BigDecimal.valueOf(this).stripTrailingZeros().toPlainString()
}