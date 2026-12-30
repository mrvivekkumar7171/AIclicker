package com.thesoftmax.aiclicker.core.common.designsystem.theme.colors

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver

/** Background of a selected or highlighted list row: a light primary tint over [ColorScheme.surfaceContainer]. */
val ColorScheme.selectedRowContainer: Color
    get() = primary.copy(alpha = SELECTED_ROW_TINT_ALPHA).compositeOver(surfaceContainer)

private const val SELECTED_ROW_TINT_ALPHA = 0.12f
