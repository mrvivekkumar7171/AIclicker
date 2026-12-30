package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.priority

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getEventsPrioritySlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.EVENTS_PRIORITY_BASICS,
        nameRes = R.string.tutorial_slideshow_events_priority_title,
        shortDescriptionRes = R.string.tutorial_slideshow_events_priority_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_events_priority_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_event_priority,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_events_priority_step_2_text,
                tutorialImage = R.drawable.tutorial_instructions_group_priority,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_events_priority_step_3_text,
                tutorialImage = R.drawable.tutorial_instructions_keep_executing,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
        ),
    )
