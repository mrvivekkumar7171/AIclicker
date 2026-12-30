package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.click

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getClickActionOffsetSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.CLICK_ACTION_OFFSET,
        nameRes = R.string.tutorial_slideshow_click_action_offset_title,
        shortDescriptionRes = R.string.tutorial_slideshow_click_action_offset_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_click_action_offset_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_click_offset,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_PORTRAIT,
            ),
        ),
    )
