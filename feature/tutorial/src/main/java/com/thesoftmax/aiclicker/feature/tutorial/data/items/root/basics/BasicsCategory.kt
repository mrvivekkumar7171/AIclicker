package com.thesoftmax.aiclicker.feature.tutorial.data.items.root.basics

import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory


internal fun getBasicsCategory() =
    TutorialCategory(
        type = TutorialCategory.Type.BASICS,
        nameRes = R.string.tutorial_category_basics_name,
        shortDescriptionRes = R.string.tutorial_category_basics_desc_short,
        longDescriptionRes = R.string.tutorial_category_basics_desc_long,
        iconRes = R.drawable.ic_category_basics,
        content = listOf(
            TutorialCategory.Content.Divider,
            TutorialCategory.Content.Category(TutorialCategory.Type.CONDITIONS),
            TutorialCategory.Content.Category(TutorialCategory.Type.ACTIONS),
        ),
    )