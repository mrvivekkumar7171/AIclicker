package com.thesoftmax.aiclicker.feature.tutorial.domain.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes


sealed interface TutorialCategoryUiState {

    data object Loading : TutorialCategoryUiState

    data class Loaded(
        @field:StringRes val categoryNameRes: Int,
        val items: List<TutorialCategoryUiItems>,
    ) : TutorialCategoryUiState
}

sealed interface TutorialCategoryUiItems {

    data class Header(
        @field:StringRes val categoryNameRes: Int,
        @field:StringRes val descriptionRes: Int,
        @field:DrawableRes val iconRes: Int,
    ): TutorialCategoryUiItems

    data object SectionDivider : TutorialCategoryUiItems

    sealed interface Item : TutorialCategoryUiItems {

        val nameRes: Int
        val descriptionRes: Int

        data class Category(
            val type: TutorialCategory.Type,
            @field:StringRes override val nameRes: Int,
            @field:StringRes override val descriptionRes: Int,
            @field:DrawableRes val iconRes: Int,
        ) : Item

        data class Tutorial(
            val type: TutorialItem.Type,
            @field:StringRes override val nameRes: Int,
            @field:StringRes override val descriptionRes: Int,
            val tutorialCompleted: Boolean,
        ) : Item

        data class Slideshow(
            val type: TutorialSlideshow.Type,
            @field:StringRes override val nameRes: Int,
            @field:StringRes override val descriptionRes: Int,
        ) : Item
    }
}
