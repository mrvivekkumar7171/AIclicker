package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.priority

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow


internal fun getEventsPriorityCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.EVENTS_PRIORITY,
        nameRes = R.string.tutorial_category_events_priority_name,
        shortDescriptionRes = R.string.tutorial_category_events_priority_desc_short,
        longDescriptionRes = R.string.tutorial_category_events_priority_desc_long,
        iconRes = R.drawable.ic_priority,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.EVENTS_PRIORITY_BASICS),
            TutorialCategory.Content.Tutorial(TutorialItem.Type.EVENTS_PRIORITY),
        ),
    )