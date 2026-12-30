package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.state

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getEventsStateBasicsSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.EVENTS_STATE_BASICS,
        nameRes = R.string.tutorial_slideshow_events_state_basics_title,
        shortDescriptionRes = R.string.tutorial_slideshow_events_state_basics_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_events_state_basics_step_1_text,
                tutorialImage = R.drawable.ic_action_toggle_event,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_events_state_basics_step_2_text,
                tutorialImage = R.drawable.tutorial_instructions_toggle_event,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_events_state_basics_step_3_text,
                tutorialImage = R.drawable.ds_ic_cancel,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )
