package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.intent

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getIntentActionSlideshow() =
    TutorialSlideshow(
        type = TutorialSlideshow.Type.INTENT_ACTION,
        nameRes = R.string.tutorial_slideshow_intent_action_title,
        shortDescriptionRes = R.string.tutorial_slideshow_intent_action_desc,
        slideshowItems = listOf(
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_intent_action_step_1_text,
                tutorialImage = R.drawable.ic_action_send_intent,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_intent_action_step_2_text,
                tutorialImage = R.drawable.ic_warning,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
            TutorialSlideshow.SlideshowItem(
                tutorialTextRes = R.string.tutorial_slideshow_intent_action_step_3_text,
                tutorialImage = R.drawable.ic_third_party_apps,
                tutorialImageFormat = TutorialSlideshow.ImageFormat.ICON,
            ),
        ),
    )
