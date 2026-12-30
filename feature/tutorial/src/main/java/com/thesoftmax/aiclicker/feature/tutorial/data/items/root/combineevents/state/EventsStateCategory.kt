package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.combineevents.state

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow


internal fun getEventsStateCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.EVENTS_STATE,
        nameRes = R.string.tutorial_category_events_state_name,
        shortDescriptionRes = R.string.tutorial_category_events_state_desc_short,
        longDescriptionRes = R.string.tutorial_category_events_state_desc_long,
        iconRes = R.drawable.ic_action_toggle_event,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.EVENTS_STATE_BASICS),
            TutorialCategory.Content.Tutorial(TutorialItem.Type.EVENTS_STATE),
        ),
    )