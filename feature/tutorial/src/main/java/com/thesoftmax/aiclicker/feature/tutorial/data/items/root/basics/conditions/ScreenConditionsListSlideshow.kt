package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getScreenConditionsListSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.SCREEN_CONDITIONS_LIST,
        nameRes = R.string.tutorial_slideshow_conditions_list_title,
        shortDescriptionRes = R.string.tutorial_slideshow_conditions_list_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_conditions_list_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_action_order,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_conditions_list_step_2_text,
                tutorialImage = R.drawable.ic_priority,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )