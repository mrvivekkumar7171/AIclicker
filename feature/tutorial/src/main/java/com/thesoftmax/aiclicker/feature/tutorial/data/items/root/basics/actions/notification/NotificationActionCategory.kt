package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.notification

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getNotificationActionCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.NOTIFICATION_ACTION,
        nameRes = R.string.tutorial_category_notification_action_name,
        shortDescriptionRes = R.string.tutorial_category_notification_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_notification_action_desc_long,
        iconRes = R.drawable.ic_action_notification,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.NOTIFICATION_ACTION),
        ),
    )
