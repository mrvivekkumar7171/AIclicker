package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.selection

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition.GetImageConditionBitmapUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition.GetScreenConditionUiItemUseCase

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

/** ViewModel for the [ScreenConditionSelectionDialog]. */
@OverlayViewModel
class ScreenConditionSelectionViewModel @Inject constructor(
    destination: OverlayDestination,
    private val getImageConditionBitmap: GetImageConditionBitmapUseCase,
    getScreenConditionUiItem: GetScreenConditionUiItemUseCase,
) : ViewModel() {

    private val selectionDestination: ScreenConditionSelectionDestination =
        destination as ScreenConditionSelectionDestination
    private val conditions: List<ScreenCondition> = selectionDestination.conditions

    val uiState: StateFlow<ScreenConditionSelectionUiState> = MutableStateFlow(
        ScreenConditionSelectionUiState(
            conditions = conditions.map { getScreenConditionUiItem(it) },
            isFirstDetectedSelectable = selectionDestination.onFirstDetectedSelected != null && conditions.isNotEmpty(),
        )
    ).asStateFlow()

    /** @return the selectable condition with this [id], null if there is none. */
    fun getCondition(id: Identifier): ScreenCondition? =
        conditions.find { it.id == id }

    suspend fun getConditionBitmap(condition: ScreenCondition.Image): Bitmap? =
        getImageConditionBitmap(condition)
}
