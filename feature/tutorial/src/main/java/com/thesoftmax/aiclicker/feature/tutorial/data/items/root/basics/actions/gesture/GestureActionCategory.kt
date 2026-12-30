package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.gesture

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getGestureActionCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.GESTURE_ACTION,
        nameRes = R.string.tutorial_category_gesture_action_name,
        shortDescriptionRes = R.string.tutorial_category_gesture_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_gesture_action_desc_long,
        iconRes = R.drawable.ic_action_gesture,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.GESTURE_ACTION),
        ),
    )
