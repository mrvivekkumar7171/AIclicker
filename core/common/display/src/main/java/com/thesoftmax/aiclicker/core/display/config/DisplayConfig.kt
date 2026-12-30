package com.thesoftmax.aiclicker.core.display.config

import android.content.res.Configuration
import android.graphics.Point

/**
 * The configuration of the device main display, as provided by [DisplayConfigManager].
 *
 * @param sizePx the size of the display, in pixels. Width and height are swapped with the orientation.
 * @param orientation the orientation of the display. One of [Configuration.ORIENTATION_PORTRAIT],
 * [Configuration.ORIENTATION_LANDSCAPE] or [Configuration.ORIENTATION_UNDEFINED].
 * @param safeInsetTopPx the height of the top display cutout area, in pixels. 0 if there is none.
 * @param roundedCorners the rounded corners of the display. A corner is null when it isn't rounded, or when the
 * information isn't available on the device API level.
 * @param safeInsetsPx the areas of each side of the display covered by the display cutout and the system bars, in
 * pixels, whether the bars are visible or not. Only the display cutout below Android 11, nothing below Android 10.
 */
data class DisplayConfig(
    val sizePx: Point,
    val orientation: Int,
    val safeInsetTopPx: Int,
    val roundedCorners: Map<Corner, DisplayRoundedCorner?>,
    val safeInsetsPx: DisplayInsets = DisplayInsets.NONE,
)

/** The size of an area on each side of the display, in pixels, relative to its current orientation. */
data class DisplayInsets(
    val left: Int,
    val top: Int,
    val right: Int,
    val bottom: Int,
) {
    companion object {
        val NONE: DisplayInsets = DisplayInsets(0, 0, 0, 0)
    }
}

/**
 * A rounded corner of the display.
 *
 * @param centerPx the center of the circle drawing the corner, in pixels, in the display coordinates.
 * @param radiusPx the radius of the circle drawing the corner, in pixels.
 */
data class DisplayRoundedCorner(
    val centerPx: Point,
    val radiusPx: Int,
)

/** The position of a corner of the display, relative to its current orientation. */
enum class Corner {
    TOP_LEFT,
    TOP_RIGHT,
    BOTTOM_LEFT,
    BOTTOM_RIGHT,
}