package com.thesoftmax.aiclicker.core.ui.composable

import android.os.Build
import android.view.RoundedCorner

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalView

/**
 * The radius of the screen corners in pixels, 0 if they are square or unknown. Used to draw along the screen borders
 * in a ScreenOverlay.
 */
@Composable
fun rememberScreenCornerRadius(): Float {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return 0f

    return LocalView.current.rootWindowInsets
        ?.getRoundedCorner(RoundedCorner.POSITION_TOP_LEFT)
        ?.radius
        ?.toFloat()
        ?: 0f
}
