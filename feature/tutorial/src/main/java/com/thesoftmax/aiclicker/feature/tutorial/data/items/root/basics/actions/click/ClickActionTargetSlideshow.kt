package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.click

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getClickActionTargetSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.CLICK_ACTION_TARGET,
        nameRes = R.string.tutorial_slideshow_click_action_target_title,
        shortDescriptionRes = R.string.tutorial_slideshow_click_action_target_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_click_action_target_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_click_target_type,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_click_action_target_step_2_text,
                tutorialImage = R.drawable.tutorial_instructions_click_target_static,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_click_action_target_step_3_text,
                tutorialImage = R.drawable.tutorial_instructions_click_target_condition_and,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_LARGE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_click_action_target_step_4_text,
                tutorialImage = R.drawable.tutorial_instructions_click_target_condition_or,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
        ),
    )
