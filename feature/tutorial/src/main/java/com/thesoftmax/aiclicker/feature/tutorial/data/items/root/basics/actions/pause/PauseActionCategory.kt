package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.pause

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getPauseActionCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.PAUSE_ACTION,
        nameRes = R.string.tutorial_category_pause_action_name,
        shortDescriptionRes = R.string.tutorial_category_pause_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_pause_action_desc_long,
        iconRes = R.drawable.ic_action_pause,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.PAUSE_ACTION),
        ),
    )
