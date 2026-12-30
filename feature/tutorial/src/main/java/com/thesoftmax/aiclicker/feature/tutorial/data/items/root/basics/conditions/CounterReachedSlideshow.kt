package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow


internal fun getCounterReachedSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.COUNTER_REACHED_CONDITION,
        nameRes = R.string.tutorial_slideshow_counter_reached_title,
        shortDescriptionRes = R.string.tutorial_slideshow_counter_reached_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_counter_reached_step_1_text,
                tutorialImage = R.drawable.ic_condition_counter_reached,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )