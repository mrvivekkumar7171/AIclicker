package com.thesoftmax.aiclicker.feature.tutorial.ui.list

import android.content.Intent
import androidx.activity.ComponentActivity
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute

import com.thesoftmax.aiclicker.core.common.accessibility.domain.LocalAccessibilityServiceConnection
import com.thesoftmax.aiclicker.core.common.permissions.domain.usecase.RequestServicePermissionsUseCase
import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialRepository
import com.thesoftmax.aiclicker.feature.tutorial.data.mapping.toTutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.domain.GetTutorialCategoryUseCase
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategoryUiState
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialItem
import com.thesoftmax.aiclicker.feature.tutorial.navigation.TutorialListRoute

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

import javax.inject.Inject

/** ViewModel for the [TutorialListScreen]. */
@HiltViewModel
class TutorialListViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val accessibilityServiceConnection: LocalAccessibilityServiceConnection,
    private val requestServicePermissions: RequestServicePermissionsUseCase,
    private val tutorialRepository: TutorialRepository,
    getTutorialCategoryUseCase: GetTutorialCategoryUseCase,
) : ViewModel() {

    val uiState: StateFlow<TutorialCategoryUiState> =
        getTutorialCategoryUseCase(savedStateHandle.toRoute<TutorialListRoute>().categoryType)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(3_000), TutorialCategoryUiState.Loading)

    fun startPermissionFlowIfNeeded(activity: ComponentActivity, onAllGranted: () -> Unit) {
        requestServicePermissions(
            activity = activity,
            isServiceRunning = { accessibilityServiceConnection.isServiceStarted() },
            onAllGranted = onAllGranted,
        )
    }

    fun startTutorial(type: TutorialItem.Type, resultCode: Int, data: Intent) {
        tutorialRepository.startTutorial(type.toTutorialItem().getTutorial(), resultCode, data)
    }

    fun stopTutorial() {
        tutorialRepository.stopTutorial()
    }
}
