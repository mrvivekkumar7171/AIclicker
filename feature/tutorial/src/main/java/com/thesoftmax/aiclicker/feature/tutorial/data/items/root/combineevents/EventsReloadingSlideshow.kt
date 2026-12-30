package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getEventsReloadingSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.EVENTS_RELOADING,
        nameRes = R.string.tutorial_slideshow_events_reloading_title,
        shortDescriptionRes = R.string.tutorial_slideshow_events_reloading_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_events_reloading_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_event_reloading,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
        ),
    )
