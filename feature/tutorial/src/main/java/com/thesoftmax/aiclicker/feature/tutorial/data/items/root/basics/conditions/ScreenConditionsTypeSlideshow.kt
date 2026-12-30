package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getScreenConditionsTypeSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.SCREEN_CONDITIONS_TYPE,
        nameRes = R.string.tutorial_slideshow_screen_condition_type_title,
        shortDescriptionRes = R.string.tutorial_slideshow_screen_condition_type_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_screen_condition_type_step_1_text,
                tutorialImage = R.drawable.ic_condition_color,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_screen_condition_type_step_2_text,
                tutorialImage = R.drawable.ic_condition_image,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_screen_condition_type_step_3_text,
                tutorialImage = R.drawable.ic_condition_text,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )