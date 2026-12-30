package com.thesoftmax.aiclicker.core.common.designsystem.theme.dimensions

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


/** Fixed sizes of the app components. */
@Immutable
data class Dimensions(
    val minTouchTarget: Dp = 48.dp,
    val itemHeight: Dp = 48.dp,
    val itemHeightBig: Dp = 62.dp,
    val fieldMinHeight: Dp = 48.dp,
    val errorBadgeSize: Dp = 6.dp,
    val dialogTopBarHeight: Dp = 65.dp,
    val dialogNavigationMinHeight: Dp = 600.dp,
    val dialogSelectionMinHeight: Dp = 400.dp,
    val dialogChoiceIconSize: Dp = 32.dp,
    val dropdownIconSize: Dp = 24.dp,
    val iconButtonIconSize: Dp = 24.dp,
    val titleButtonWidth: Dp = 56.dp,
    val titleButtonIconSize: Dp = 20.dp,
    val overlayMenuButtonSize: Dp = 48.dp,
    val segmentedButtonHeight: Dp = 32.dp,
    val segmentedButtonMinWidth: Dp = 40.dp,
    val elevationLevel2: Dp = 3.dp,
    val elevationLevel3: Dp = 6.dp,
)
