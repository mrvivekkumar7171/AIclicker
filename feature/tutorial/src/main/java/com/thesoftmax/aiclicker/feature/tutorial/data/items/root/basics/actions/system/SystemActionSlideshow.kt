package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.system

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getSystemActionSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.SYSTEM_ACTION,
        nameRes = R.string.tutorial_slideshow_system_action_title,
        shortDescriptionRes = R.string.tutorial_slideshow_system_action_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_system_action_step_1_text,
                tutorialImage = R.drawable.ic_action_system,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )
