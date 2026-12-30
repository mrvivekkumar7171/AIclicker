package com.thesoftmax.aiclicker.feature.tutorial.domain

import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialRepository
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.mapping.toTutorialCategory
import com.thesoftmax.aiclicker.feature.tutorial.data.mapping.toTutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.data.mapping.toTutorialSlideshow
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategoryUiItems
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategoryUiState

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

class GetTutorialCategoryUseCase @Inject constructor(
    private val tutorialRepository: TutorialRepository,
) {


    operator fun invoke(categoryType: TutorialCategory.Type = TutorialCategory.Type.ROOT): Flow<TutorialCategoryUiState> =
        tutorialRepository.tutorialsCompletionState
            .map { completionStateMap -> categoryType.toTutorialCategory().toUiState(completionStateMap) }
            .onStart { emit(TutorialCategoryUiState.Loading) }

    private fun TutorialCategory.toUiState(completionState: Map<String, Boolean>): TutorialCategoryUiState =
        TutorialCategoryUiState.Loaded(
            categoryNameRes = nameRes,
            items = buildList {
                add(this@toUiState.toHeaderUiItem())
                addAll(content.map { it.toUiItem(completionState) })
            }
        )

    private fun TutorialCategory.toHeaderUiItem(): TutorialCategoryUiItems.Header =
        TutorialCategoryUiItems.Header(
            categoryNameRes = nameRes,
            descriptionRes = longDescriptionRes,
            iconRes = iconRes,
        )

    private fun TutorialCategory.Content.toUiItem(completionState: Map<String, Boolean>): TutorialCategoryUiItems =
        when (this) {
            is TutorialCategory.Content.Divider -> TutorialCategoryUiItems.SectionDivider
            is TutorialCategory.Content.Category -> toCategoryUiItem()
            is TutorialCategory.Content.Tutorial -> toTutorialUiItem(completionState)
            is TutorialCategory.Content.Slideshow -> toSlideshowUiItem()
        }

    private fun TutorialCategory.Content.Category.toCategoryUiItem(): TutorialCategoryUiItems.Item.Category {
        val category = type.toTutorialCategory()
        return TutorialCategoryUiItems.Item.Category(
            type = type,
            nameRes = category.nameRes,
            descriptionRes = category.shortDescriptionRes,
            iconRes = category.iconRes,
        )
    }

    private fun TutorialCategory.Content.Tutorial.toTutorialUiItem(
        completionState: Map<String, Boolean>,
    ): TutorialCategoryUiItems.Item.Tutorial {
        val item = type.toTutorialItem()
        val info = item.getTutorialInfo()
        val isCompleted = completionState[info.id] == true

        return TutorialCategoryUiItems.Item.Tutorial(
            type = type,
            nameRes = info.nameResId,
            descriptionRes = info.descResId,
            tutorialCompleted = isCompleted,
        )
    }

    private fun TutorialCategory.Content.Slideshow.toSlideshowUiItem(): TutorialCategoryUiItems.Item.Slideshow {
        val slideshow = type.toTutorialSlideshow()
        return TutorialCategoryUiItems.Item.Slideshow(
            type = type,
            nameRes = slideshow.nameRes,
            descriptionRes = slideshow.shortDescriptionRes,
        )
    }

}