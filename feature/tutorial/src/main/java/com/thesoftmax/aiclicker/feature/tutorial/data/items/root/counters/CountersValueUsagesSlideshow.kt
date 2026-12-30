package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.counters

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getCountersValueUsagesSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.COUNTERS_VALUE_USAGES,
        nameRes = R.string.tutorial_slideshow_counters_value_usages_title,
        shortDescriptionRes = R.string.tutorial_slideshow_counters_value_usages_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_counters_value_usages_step_1_text,
                tutorialImage = R.drawable.ic_action_notification,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_counters_value_usages_step_2_text,
                tutorialImage = R.drawable.ic_action_set_text,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_counters_value_usages_step_3_text,
                tutorialImage = R.drawable.tutorial_instructions_debug_report_counters,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
        ),
    )
