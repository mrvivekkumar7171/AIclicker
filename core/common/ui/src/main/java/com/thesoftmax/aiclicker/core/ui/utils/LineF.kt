package com.thesoftmax.aiclicker.core.ui.utils

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.PointF


data class LineF(val start: PointF = PointF(), val end: PointF = PointF()) {

    fun setStart(x: Float, y: Float) {
        start.set(x, y)
    }

    fun setEnd(x: Float, y: Float) {
        end.set(x, y)
    }

    fun clear() {
        setStart(0f, 0f)
        setEnd(0f, 0f)
    }
}

fun Canvas.drawLine(line: LineF, paint: Paint) =
    drawLine(line.start.x, line.start.y, line.end.x, line.end.y, paint)

