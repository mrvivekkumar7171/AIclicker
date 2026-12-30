package com.thesoftmax.aiclicker.core.base.extensions

import android.graphics.Point
import android.graphics.Rect

/**
 * Get the width and height of this Rect.
 *
 * @return the size.
 */
fun Rect.size(): Point = Point(width(), height())

/** Ensure the rectangle is at least the provided minimal width and height. */
fun Rect.ensureMinSize(minWidth: Int = 1, minHeight: Int = 1): Rect =
    Rect(
        left,
        top,
        if (left != 0 && right != 0 && left == right) left + minWidth else right,
        if (top != 0 && bottom != 0 && top == bottom) top + minWidth else bottom,
    )