package com.thesoftmax.aiclicker.feature.tutorial.data.items.root

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory


internal fun getRootCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.ROOT,
        nameRes = R.string.tutorial_category_root_name,
        shortDescriptionRes = R.string.tutorial_category_root_desc_long, // Unused for root
        longDescriptionRes = R.string.tutorial_category_root_desc_long,
        iconRes = R.drawable.ic_tutorials,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Category(TutorialCategory.Type.BASICS),
            TutorialCategory.Content.Category(TutorialCategory.Type.COMBINE_CONDITIONS),
            TutorialCategory.Content.Category(TutorialCategory.Type.COMBINE_EVENTS),
            TutorialCategory.Content.Category(TutorialCategory.Type.COUNTERS),
        ),
    )