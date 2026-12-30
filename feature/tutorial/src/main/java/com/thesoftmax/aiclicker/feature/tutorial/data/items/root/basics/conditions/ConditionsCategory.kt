package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getConditionsCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.CONDITIONS,
        nameRes = R.string.tutorial_category_screen_condition_name,
        shortDescriptionRes = R.string.tutorial_category_screen_condition_desc_short,
        longDescriptionRes = R.string.tutorial_category_screen_condition_desc_long,
        iconRes = R.drawable.ic_screen_event,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Category(TutorialCategory.Type.IMAGE_CONDITION),
            TutorialCategory.Content.Category(TutorialCategory.Type.COLOR_CONDITION),
            TutorialCategory.Content.Category(TutorialCategory.Type.TEXT_CONDITION),
            TutorialCategory.Content.Category(TutorialCategory.Type.NUMBER_CONDITION),
            TutorialCategory.Content.Tutorial(TutorialItem.Type.TIMER_REACHED_CONDITION),
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.COUNTER_REACHED_CONDITION),
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.BROADCAST_RECEIVED_CONDITION),
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.SCREEN_CONDITIONS_TYPE),
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.SCREEN_CONDITIONS_DETECTION_THRESHOLD),
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.SCREEN_CONDITIONS_LIST),
        ),
    )
