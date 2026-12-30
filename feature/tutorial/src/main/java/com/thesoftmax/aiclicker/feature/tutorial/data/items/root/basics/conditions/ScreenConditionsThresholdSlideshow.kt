package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getScreenConditionsThresholdSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.SCREEN_CONDITIONS_DETECTION_THRESHOLD,
        nameRes = R.string.tutorial_slideshow_screen_condition_threshold_title,
        shortDescriptionRes = R.string.tutorial_slideshow_screen_condition_threshold_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_screen_condition_threshold_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_test_condition,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_screen_condition_threshold_step_2_text,
                tutorialImage = R.drawable.tutorial_instructions_condition_threshold,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_screen_condition_threshold_step_3_text,
                tutorialImage = R.drawable.tutorial_instructions_detection_resolution,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
        ),
    )