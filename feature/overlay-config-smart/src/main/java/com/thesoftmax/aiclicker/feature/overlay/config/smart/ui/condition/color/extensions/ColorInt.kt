package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.color.extensions

import android.graphics.Color
import androidx.annotation.ColorInt


fun Int.toRgbaHexString(): String {
    val a = (this shr 24) and 0xFF
    val r = (this shr 16) and 0xFF
    val g = (this shr 8) and 0xFF
    val b = this and 0xFF
    return "#%02X%02X%02X%02X".format(r, g, b, a)
}

fun Int.getRedValue(): Int =
    (this shr 16) and 0xFF

fun Int.getGreenValue(): Int =
    (this shr 8) and 0xFF

fun Int.getBlueValue(): Int =
    this and 0xFF

@ColorInt
fun rgbToColorInt(red: Int, green: Int, blue: Int): Int =
    Color.rgb(
        red.coerceIn(0, 255),
        green.coerceIn(0, 255),
        blue.coerceIn(0, 255),
    )
