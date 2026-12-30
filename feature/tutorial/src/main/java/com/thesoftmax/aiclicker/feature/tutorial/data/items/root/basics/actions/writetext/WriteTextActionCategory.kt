package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.actions.writetext

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialSlideshow

internal fun getWriteTextActionCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.WRITE_TEXT_ACTION,
        nameRes = R.string.tutorial_category_write_text_action_name,
        shortDescriptionRes = R.string.tutorial_category_write_text_action_desc_short,
        longDescriptionRes = R.string.tutorial_category_write_text_action_desc_long,
        iconRes = R.drawable.ic_action_set_text,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Slideshow(TutorialSlideshow.Type.WRITE_TEXT_ACTION),
        ),
    )
