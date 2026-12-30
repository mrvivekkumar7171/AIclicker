package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getActionsCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.ACTIONS,
        nameRes = R.string.tutorial_category_action_name,
        shortDescriptionRes = R.string.tutorial_category_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_action_desc_long,
        iconRes = R.drawable.ic_action_click,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.ACTIONS_LIST),
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Category(TutorialCategory.Type.CLICK_ACTION),
            TutorialCategory.Content.Category(TutorialCategory.Type.GESTURE_ACTION),
            TutorialCategory.Content.Category(TutorialCategory.Type.PAUSE_ACTION),
            TutorialCategory.Content.Category(TutorialCategory.Type.WRITE_TEXT_ACTION),
            TutorialCategory.Content.Category(TutorialCategory.Type.SYSTEM_ACTION),
            TutorialCategory.Content.Category(TutorialCategory.Type.CHANGE_COUNTER_ACTION),
            TutorialCategory.Content.Category(TutorialCategory.Type.TOGGLE_EVENT_ACTION),
            TutorialCategory.Content.Category(TutorialCategory.Type.NOTIFICATION_ACTION),
            TutorialCategory.Content.Category(TutorialCategory.Type.INTENT_ACTION),
        ),
    )
