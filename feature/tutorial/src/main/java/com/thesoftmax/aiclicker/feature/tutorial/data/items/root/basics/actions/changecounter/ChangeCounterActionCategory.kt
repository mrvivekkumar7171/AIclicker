package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.changecounter

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getChangeCounterActionCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.CHANGE_COUNTER_ACTION,
        nameRes = R.string.tutorial_category_change_counter_action_name,
        shortDescriptionRes = R.string.tutorial_category_change_counter_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_change_counter_action_desc_long,
        iconRes = R.drawable.ic_action_change_counter,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.CHANGE_COUNTER_ACTION),
        ),
    )
