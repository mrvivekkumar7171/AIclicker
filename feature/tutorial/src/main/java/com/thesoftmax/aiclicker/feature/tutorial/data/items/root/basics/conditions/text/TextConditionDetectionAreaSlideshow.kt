package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.text

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getTextConditionsDetectionAreaSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.TEXT_CONDITION_DETECTION_AREA,
        nameRes = R.string.tutorial_slideshow_text_condition_area_title,
        shortDescriptionRes = R.string.tutorial_slideshow_text_condition_area_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_text_condition_area_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_text_capture_sizing,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_text_condition_area_step_2_text,
                tutorialImage = R.drawable.tutorial_instructions_text_capture_sizing_four,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
        ),
    )
