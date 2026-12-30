package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/**
 * An optional image shown inside a [TutorialStep.TutorialOverlay].
 *
 * @property imageResId drawable resource for the image itself.
 * @property imageDescResId string resource for the image's content description (accessibility).
 */
data class TutorialStepImage(
    @field:DrawableRes val imageResId: Int,
    @field:StringRes val imageDescResId: Int,
)