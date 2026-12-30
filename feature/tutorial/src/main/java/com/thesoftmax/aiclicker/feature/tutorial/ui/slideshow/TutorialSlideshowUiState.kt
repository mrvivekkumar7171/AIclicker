package com.thesoftmax.aiclicker.feature.tutorial.ui.slideshow

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal data class TutorialSlideshowUiState(
    @field:StringRes val titleRes: Int,
    val pages: List<TutorialSlideshowPageUiState>,
)

internal data class TutorialSlideshowPageUiState(
    @field:StringRes val textRes: Int,
    @field:DrawableRes val imageRes: Int,
    val imageWidth: Dp,
    val imageHeight: Dp,
    val imageMargin: Dp,
)

internal fun TutorialSlideshow.toUiState(): TutorialSlideshowUiState =
    TutorialSlideshowUiState(
        titleRes = nameRes,
        pages = slideshowItems.map { item ->
            TutorialSlideshowPageUiState(
                textRes = item.tutorialTextRes,
                imageRes = item.tutorialImage,
                imageWidth = item.tutorialImageFormat.widthDp.dp,
                imageHeight = item.tutorialImageFormat.heightDp.dp,
                imageMargin = item.tutorialImageFormat.marginDp.dp,
            )
        },
    )
