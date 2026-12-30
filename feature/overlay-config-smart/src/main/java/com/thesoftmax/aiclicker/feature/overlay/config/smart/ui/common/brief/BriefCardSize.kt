package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.brief

import android.content.res.Configuration

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp

/** The width of a card in a brief panel, depending on the orientation. */
internal val briefCardWidth: Dp
    @Composable
    @ReadOnlyComposable
    get() =
        if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE) BriefCardWidthLandscape
        else BriefCardWidthPortrait

/** The width of a card in a brief panel in portrait, as the portraitItemWidth of an ItemBriefScreenOverlay. */
internal val BriefCardWidthPortrait = 300.dp
private val BriefCardWidthLandscape = 225.dp

/** The size of a card in a brief panel in landscape, as the landscapeItemSize of an ItemBriefScreenOverlay. */
internal val BriefCardLandscapeSize = DpSize(BriefCardWidthLandscape, 80.dp)
