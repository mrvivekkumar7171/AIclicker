package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.number

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getNumberConditionsDetectionAreaSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.NUMBER_CONDITION_DETECTION_AREA,
        nameRes = R.string.tutorial_slideshow_number_condition_area_title,
        shortDescriptionRes = R.string.tutorial_slideshow_number_condition_area_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_number_condition_area_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_number_capture_sizing,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
        ),
    )