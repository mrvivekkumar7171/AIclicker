package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.mainmenu

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.navigation.navigator.getRevenueNavigator
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.dumb.engine.DumbEngine
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain.DumbEditionRepository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

import javax.inject.Inject

@OverlayViewModel
internal class DumbMainMenuModel @Inject constructor(
    private val dumbEditionRepository: DumbEditionRepository,
    private val dumbEngine: DumbEngine,
    private val revenueRepository: IRevenueRepository,
) : ViewModel() {

    private val dumbScenarioDbId: StateFlow<Long?> = dumbEngine.dumbScenario
        .map { it?.id?.databaseId }
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val uiState: StateFlow<DumbMainMenuUiState?> = combine(
        dumbEngine.isRunning,
        dumbEditionRepository.isEditionSynchronized,
        dumbEngine.dumbScenario,
    ) { isPlaying, isSynchronized, scenario ->
        DumbMainMenuUiState(
            isPlaying = isPlaying,
            isPlayButtonEnabled = isSynchronized && scenario?.isValid() == true,
        )
    }.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    fun toggleScenarioPlay(context: Context) {
        when {
            dumbEngine.isRunning.value -> dumbEngine.stopDumbScenario()
            revenueRepository.tryAutoActivateAdFreeForPlayback() -> dumbEngine.startDumbScenario()
            else -> context.getRevenueNavigator().startPaywallActivity(context)
        }
    }

    fun stopScenarioPlay(): Boolean {
        if (!dumbEngine.isRunning.value) return false

        dumbEngine.stopDumbScenario()
        return true
    }

    fun startScenarioEdition(onEditionStarted: () -> Unit) {
        val scenarioDbId = dumbScenarioDbId.value ?: return

        viewModelScope.launch(Dispatchers.IO) {
            if (dumbEditionRepository.startEdition(scenarioDbId)) {
                withContext(Dispatchers.Main) { onEditionStarted() }
            }
        }
    }

    fun saveScenarioChanges() {
        viewModelScope.launch(Dispatchers.IO) {
            dumbEditionRepository.saveEditions()
        }
    }

    fun cancelScenarioChanges() {
        dumbEditionRepository.stopEdition()
    }

    override fun onCleared() {
        cancelScenarioChanges()
    }
}
