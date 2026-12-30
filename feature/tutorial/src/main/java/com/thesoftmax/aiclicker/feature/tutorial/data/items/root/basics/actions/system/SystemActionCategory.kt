package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.system

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getSystemActionCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.SYSTEM_ACTION,
        nameRes = R.string.tutorial_category_system_action_name,
        shortDescriptionRes = R.string.tutorial_category_system_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_system_action_desc_long,
        iconRes = R.drawable.ic_action_system,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.SYSTEM_ACTION),
        ),
    )
