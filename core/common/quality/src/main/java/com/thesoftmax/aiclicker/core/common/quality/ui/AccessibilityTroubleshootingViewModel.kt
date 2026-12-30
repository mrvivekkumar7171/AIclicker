package com.thesoftmax.aiclicker.core.common.quality.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.quality.domain.QualityRepository

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
internal class AccessibilityTroubleshootingViewModel @Inject constructor(
    private val qualityRepository: QualityRepository,
) : ViewModel() {

    val uiState: StateFlow<AccessibilityTroubleshootingUiState> = qualityRepository.isTroubleshootingDialogVisible
        .map { isVisible ->
            if (isVisible) AccessibilityTroubleshootingUiState.Visible
            else AccessibilityTroubleshootingUiState.Hidden
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, AccessibilityTroubleshootingUiState.Hidden)

    fun onDialogClosed() {
        qualityRepository.onTroubleshootingDialogClosed()
    }

    override fun onCleared() {
        qualityRepository.onTroubleshootingDialogHostCleared()
    }
}
