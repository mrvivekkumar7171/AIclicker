package com.thesoftmax.aiclicker.core.common.designsystem.theme.styles

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Style of the overlays drawn directly over the user's screen (floating menu, selectors, debug info...).
 * They must remain readable over any app content, so they ignore the light/dark mode and dynamic colors.
 */
@Immutable
data class OverlayStyle(
    val menuBackground: Color = Color(0x77000000),
    val menuContent: Color = Color(0xFFFFFFFF),
    val viewPrimary: Color = Color(0xFFFFFFFF),
    val selectorBackground: Color = Color(0x77000000),
    val briefBackground: Color = Color(0x99000000),
    val gestureRecorder: Color = Color(0xFFF00006),
    val scrim: Color = Color(0xBB000000),
    val menuShape: Shape = RoundedCornerShape(10.dp),
    val text: TextStyle = OverlayTextStyle.copy(fontSize = 16.sp),
    val textBig: TextStyle = OverlayTextStyle.copy(fontSize = 22.sp),
    val debugText: TextStyle = OverlayTextStyle.copy(fontSize = 14.sp),
    val positionSelector: PositionSelectorStyle = PositionSelectorStyle(),
    val gestureRecorderStroke: GestureRecorderStyle = GestureRecorderStyle(),
    val pixelSelector: PixelSelectorStyle = PixelSelectorStyle(),
    val areaSelector: AreaSelectorStyle = AreaSelectorStyle(),
    val imageSelector: ImageSelectorStyle = ImageSelectorStyle(),
)

private val OverlayTextStyle = TextStyle(
    color = Color(0xFFFFFFFF),
    fontWeight = FontWeight.Medium,
)
