package com.thesoftmax.aiclicker.core.common.actions.internal.gesture.ktx

import android.graphics.Path
import android.graphics.Point
import com.thesoftmax.aiclicker.core.base.extensions.safeLineTo
import com.thesoftmax.aiclicker.core.base.extensions.safeMoveTo

internal fun Path.moveTo(position: Point): Unit =
    safeMoveTo(position.x, position.y)

internal fun Path.lineTo(position: Point): Unit =
    safeLineTo(position.x, position.y)

internal fun Path.line(from: Point, to: Point) {
    moveTo(from)
    lineTo(to)
}

/**
 * A zero length path. The framework handles it as a touch that doesn't move: the pointer stays down at [position]
 * for the whole stroke duration, without emitting a single move event.
 */
internal fun Path.hold(position: Point): Unit =
    moveTo(position)