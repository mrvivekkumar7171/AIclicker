package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.image

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getImageConditionsCaptureSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.IMAGE_CONDITION_CAPTURE,
        nameRes = R.string.tutorial_slideshow_image_condition_capture_title,
        shortDescriptionRes = R.string.tutorial_slideshow_image_condition_capture_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_image_condition_capture_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_capture_sizing,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_image_condition_capture_step_2_text,
                tutorialImage = R.drawable.tutorial_instructions_capture_transparency,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_image_condition_capture_step_3_text,
                tutorialImage = R.drawable.tutorial_instructions_capture_sizing_small,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
        ),
    )
