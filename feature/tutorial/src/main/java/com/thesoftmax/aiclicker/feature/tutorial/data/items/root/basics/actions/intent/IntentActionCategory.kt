package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.intent

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getIntentActionCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.INTENT_ACTION,
        nameRes = R.string.tutorial_category_intent_action_name,
        shortDescriptionRes = R.string.tutorial_category_intent_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_intent_action_desc_long,
        iconRes = R.drawable.ic_action_send_intent,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.INTENT_ACTION),
        ),
    )
