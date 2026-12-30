package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.notification

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getNotificationActionSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.NOTIFICATION_ACTION,
        nameRes = R.string.tutorial_slideshow_notification_action_title,
        shortDescriptionRes = R.string.tutorial_slideshow_notification_action_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_notification_action_step_1_text,
                tutorialImage = R.drawable.ic_action_notification,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_notification_action_step_2_text,
                tutorialImage = R.drawable.ic_action_notification,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )
