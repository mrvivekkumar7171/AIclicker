package com.thesoftmax.aiclicker.scenarios.viewmodel

import android.app.Activity
import android.content.Intent

import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.accessibility.domain.LocalAccessibilityServiceConnection
import com.thesoftmax.aiclicker.core.common.quality.domain.QualityRepository
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.core.common.permissions.domain.usecase.RequestServicePermissionsUseCase
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.UserConsentState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialRepository
import com.thesoftmax.aiclicker.core.settings.domain.SettingsRepository

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/** ViewModel for the ScenarioActivity, starting the scenarios selected by the user. */
@HiltViewModel
class ScenarioViewModel @Inject constructor(
    private val revenueRepository: IRevenueRepository,
    private val qualityRepository: QualityRepository,
    private val requestServicePermissions: RequestServicePermissionsUseCase,
    private val settingsRepository: SettingsRepository,
    private val serviceConnection: LocalAccessibilityServiceConnection,
    private val startScenario: StartScenarioUseCase,
    private val tutorialRepository: TutorialRepository,
) : ViewModel() {

    val userConsentState: StateFlow<UserConsentState> = revenueRepository.userConsentState
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserConsentState.UNKNOWN)

    fun isEntireScreenCaptureForced(): Boolean =
        settingsRepository.isEntireScreenCaptureForced()

    fun requestUserConsentIfNeeded(activity: Activity) {
        revenueRepository.refreshPurchases()
        revenueRepository.startUserConsentRequestUiFlowIfNeeded(activity)
    }

    fun refreshPurchaseState() {
        revenueRepository.refreshPurchases()
    }

    fun startPermissionFlowIfNeeded(activity: ComponentActivity, onAllGranted: () -> Unit) {
        requestServicePermissions(
            activity = activity,
            isServiceRunning = { serviceConnection.isServiceStarted() },
            onAllGranted = onAllGranted,
        )
    }

    fun startTroubleshootingFlowIfNeeded(activity: ComponentActivity, onCompleted: () -> Unit) {
        qualityRepository.startTroubleshootingUiFlowIfNeeded(activity, onCompleted)
    }

    /** @return true if the scenario is started, false if the foreground service permission is not granted. */
    fun loadSmartScenario(resultCode: Int, data: Intent, scenario: Scenario): Boolean =
        startScenario.startSmartScenario(resultCode, data, scenario)

    /** @return true if the scenario is started, false if the foreground service permission is not granted. */
    fun loadDumbScenario(scenario: DumbScenario): Boolean =
        startScenario.startDumbScenario(scenario)

    /** Stop the overlay UI and release all associated resources. */
    /**
     * Stop the scenario running over the activity, if any.
     * A tutorial game runs its scenario over the activity too: it is stopped by the tutorial screens instead.
     */
    fun stopScenario() {
        if (tutorialRepository.isTutorialStarted()) return
        serviceConnection.getLocalService()?.stopScenario()
    }
}
