package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.required

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.core.processing.domain.SmartProcessingRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.alphabet.AreRequiredAlphabetModelsInstalledUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.alphabet.DownloadAlphabetModelUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.alphabet.GetRequiredAlphabetModelsUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.text.alphabet.toUiState

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import javax.inject.Inject

/** ViewModel for the [RequiredAlphabetScreen], listing the alphabets required by the running scenario. */
@HiltViewModel
@OptIn(ExperimentalCoroutinesApi::class)
class RequiredAlphabetViewModel @Inject constructor(
    smartEngine: SmartProcessingRepository,
    getRequiredAlphabetModels: GetRequiredAlphabetModelsUseCase,
    areRequiredAlphabetModelsInstalled: AreRequiredAlphabetModelsInstalledUseCase,
    private val downloadAlphabetModel: DownloadAlphabetModelUseCase,
) : ViewModel() {

    /** Null while loading. */
    val uiState: StateFlow<RequiredAlphabetUiState?> = smartEngine.scenarioId
        .flatMapLatest { identifier ->
            val scenarioId = identifier?.databaseId
                ?: return@flatMapLatest flowOf(RequiredAlphabetUiState(alphabets = emptyList(), canContinue = true))

            getRequiredAlphabetModels(scenarioId)
                .combine(areRequiredAlphabetModelsInstalled(scenarioId)) { models, allInstalled ->
                    RequiredAlphabetUiState(
                        alphabets = models.map { model -> model.toUiState() },
                        canContinue = allInstalled,
                    )
                }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun onAlphabetClicked(alphabet: OCRAlphabet) {
        viewModelScope.launch { downloadAlphabetModel(alphabet) }
    }
}
