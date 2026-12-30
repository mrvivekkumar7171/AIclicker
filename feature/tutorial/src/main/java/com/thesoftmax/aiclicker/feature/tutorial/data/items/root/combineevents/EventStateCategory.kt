package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow


internal fun getCombineEventsCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.COMBINE_EVENTS,
        nameRes = R.string.tutorial_category_combine_event_name,
        shortDescriptionRes = R.string.tutorial_category_combine_event_desc_short,
        longDescriptionRes = R.string.tutorial_category_combine_event_desc_long,
        iconRes = R.drawable.ic_screen_event,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Category(TutorialCategory.Type.EVENTS_PRIORITY),
            TutorialCategory.Content.Category(TutorialCategory.Type.EVENTS_STATE),
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.EVENTS_RELOADING),
        ),
    )