package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.changeeventstate

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getChangeEventStateActionCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.TOGGLE_EVENT_ACTION,
        nameRes = R.string.tutorial_category_change_event_state_action_name,
        shortDescriptionRes = R.string.tutorial_category_change_event_state_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_change_event_state_action_desc_long,
        iconRes = R.drawable.ic_action_toggle_event,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.TOGGLE_EVENT_ACTION),
        ),
    )
