package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow


internal fun getBroadcastReceivedSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.BROADCAST_RECEIVED_CONDITION,
        nameRes = R.string.tutorial_slideshow_broadcast_received_title,
        shortDescriptionRes = R.string.tutorial_slideshow_broadcast_received_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_broadcast_received_step_1_text,
                tutorialImage = R.drawable.ic_condition_broadcast_received,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )