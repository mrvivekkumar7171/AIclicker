package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.changecounter

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getChangeCounterActionSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.CHANGE_COUNTER_ACTION,
        nameRes = R.string.tutorial_slideshow_change_counter_action_title,
        shortDescriptionRes = R.string.tutorial_slideshow_change_counter_action_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_change_counter_action_step_1_text,
                tutorialImage = R.drawable.ic_numbers,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_change_counter_action_step_2_text,
                tutorialImage = R.drawable.ic_action_change_counter,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )
