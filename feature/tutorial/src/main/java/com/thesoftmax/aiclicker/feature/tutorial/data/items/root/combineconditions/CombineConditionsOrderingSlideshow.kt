package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineconditions

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getCombineConditionsOrderingSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.COMBINE_CONDITIONS_ORDERING,
        nameRes = R.string.tutorial_slideshow_combine_conditions_ordering_title,
        shortDescriptionRes = R.string.tutorial_slideshow_combine_conditions_ordering_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_combine_conditions_ordering_step_1_text,
                tutorialImage = R.drawable.tutorial_instructions_condition_operator_and,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_combine_conditions_ordering_step_2_text,
                tutorialImage = R.drawable.tutorial_instructions_condition_operator_or,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.IMAGE_SQUARE,
            ),
        ),
    )
