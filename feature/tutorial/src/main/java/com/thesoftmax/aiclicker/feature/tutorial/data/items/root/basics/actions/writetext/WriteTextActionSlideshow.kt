package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.writetext

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getWriteTextActionSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.WRITE_TEXT_ACTION,
        nameRes = R.string.tutorial_slideshow_write_text_action_title,
        shortDescriptionRes = R.string.tutorial_slideshow_write_text_action_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_write_text_action_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_set_text_focus,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_write_text_action_step_2_text,
                tutorialImage = R.drawable.ic_append_counter,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )
