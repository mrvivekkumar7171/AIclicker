package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.pause

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getPauseActionSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.PAUSE_ACTION,
        nameRes = R.string.tutorial_slideshow_pause_action_title,
        shortDescriptionRes = R.string.tutorial_slideshow_pause_action_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_pause_action_step_1_text,
                tutorialImage = R.drawable.ic_action_pause,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )
