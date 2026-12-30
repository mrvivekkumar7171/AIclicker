package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.changeeventstate

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getChangeEventStateActionSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.TOGGLE_EVENT_ACTION,
        nameRes = R.string.tutorial_slideshow_toggle_event_action_title,
        shortDescriptionRes = R.string.tutorial_slideshow_toggle_event_action_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_toggle_event_action_step_1_text,
                tutorialImage = R.drawable.ic_action_toggle_event,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_toggle_event_action_step_2_text,
                tutorialImage = R.drawable.tutorial_instructions_toggle_event,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_toggle_event_action_step_3_text,
                tutorialImage = R.drawable.ds_ic_cancel,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )
