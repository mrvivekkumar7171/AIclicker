package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.click

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getClickActionCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.CLICK_ACTION,
        nameRes = R.string.tutorial_category_click_action_name,
        shortDescriptionRes = R.string.tutorial_category_click_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_click_action_desc_long,
        iconRes = R.drawable.ic_action_click,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.CLICK_ACTION_TARGET),
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.CLICK_ACTION_OFFSET),
        ),
    )
