package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics.conditions.color

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem

internal fun getColorConditionsCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.COLOR_CONDITION,
        nameRes = R.string.tutorial_category_color_condition_name,
        shortDescriptionRes = R.string.tutorial_category_color_condition_desc_short,
        longDescriptionRes = R.string.tutorial_category_color_condition_desc_long,
        iconRes = R.drawable.ic_condition_color,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Tutorial(TutorialItem.Type.COLOR_CONDITION),
        ),
    )