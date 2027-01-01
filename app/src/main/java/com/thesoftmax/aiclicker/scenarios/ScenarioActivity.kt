package com.thesoftmax.aiclicker.scenarios

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.thesoftmax.aiclicker.R
import com.thesoftmax.aiclicker.core.base.extensions.delayDrawUntil
import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.navigation.ScreenEntries
import com.thesoftmax.aiclicker.core.common.navigation.navigator.RevenueNavigator
import com.thesoftmax.aiclicker.core.common.permissions.ui.PermissionDialogHost
import com.thesoftmax.aiclicker.core.common.quality.ui.AccessibilityTroubleshootingDialogHost
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.UserConsentState
import com.thesoftmax.aiclicker.core.display.recorder.MediaProjectionRequest
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbScenario
import com.thesoftmax.aiclicker.core.ui.errors.NoMediaProjectionDialog
import com.thesoftmax.aiclicker.feature.launcher.navigation.ScenarioNavHost
import com.thesoftmax.aiclicker.scenarios.viewmodel.ScenarioViewModel

import dagger.hilt.android.AndroidEntryPoint

import javax.inject.Inject

/**
 * Entry point activity for the application.
 * Shown when the user clicks on the launcher icon for the application, this activity will displays the list of
 * available scenarios, if any.
 */
@AndroidEntryPoint
class ScenarioActivity : AppCompatActivity() {

    /** The screens contributed to the [ScenarioNavHost] by the feature modules. */
    @Inject lateinit var screenEntries: Set<@JvmSuppressWildcards ScreenEntries>

    /** ViewModel providing the click scenarios data to the UI. */
    private val scenarioViewModel: ScenarioViewModel by viewModels()

    /** The result launcher for the projection permission dialog. */
    private val mediaProjectionRequest: MediaProjectionRequest = MediaProjectionRequest()

    /** Scenario clicked by the user. */
    private var requestedItem: Identifiable? = null

    private var isUnsupportedDeviceDialogVisible by mutableStateOf(false)
    private var shouldOpenSubscription by mutableStateOf(false)
    private var resetToHomeRequest by mutableIntStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        handleSubscriptionIntent(intent)

        setContent {
            val showDescriptions by scenarioViewModel.showDescriptionsFlow.collectAsStateWithLifecycle()

            AiClickerTheme(showDescriptions = showDescriptions) {
                ScenarioNavHost(
                    onStartScenario = ::startScenario,
                    screenEntries = screenEntries,
                    openSubscription = shouldOpenSubscription,
                    onSubscriptionOpened = { shouldOpenSubscription = false },
                    resetToHomeRequest = resetToHomeRequest,
                )
                PermissionDialogHost()
                AccessibilityTroubleshootingDialogHost()
                if (isUnsupportedDeviceDialogVisible) NoMediaProjectionDialog(onDismissed = ::finish)
            }
        }

        scenarioViewModel.requestUserConsentIfNeeded(this)

        mediaProjectionRequest.registerForActivityResult(this)

        // Splash screen is dismissed on first frame drawn, delay it until we have a user consent status
        findViewById<View>(android.R.id.content).delayDrawUntil {
            scenarioViewModel.userConsentState.value != UserConsentState.UNKNOWN
        }
    }

    override fun onStart() {
        super.onStart()

        val wasScenarioStarted = scenarioViewModel.isScenarioStarted()
        scenarioViewModel.stopScenario()
        if (wasScenarioStarted && !shouldOpenSubscription) {
            resetToHomeRequest++
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (!handleSubscriptionIntent(intent)) {
            resetToHomeRequest++
        }
    }

    override fun onResume() {
        super.onResume()
        scenarioViewModel.refreshPurchaseState()
    }

    private fun handleSubscriptionIntent(intent: Intent?): Boolean {
        if (intent?.getBooleanExtra(RevenueNavigator.EXTRA_OPEN_SUBSCRIPTION, false) == true) {
            intent.removeExtra(RevenueNavigator.EXTRA_OPEN_SUBSCRIPTION)
            shouldOpenSubscription = true
            return true
        }
        return false
    }

    private fun startScenario(item: Identifiable) {
        requestedItem = item

        scenarioViewModel.startPermissionFlowIfNeeded(
            activity = this,
            onAllGranted = ::onMandatoryPermissionsGranted,
        )
    }

    private fun onMandatoryPermissionsGranted() {
        scenarioViewModel.startTroubleshootingFlowIfNeeded(this) {
            when (val scenario = requestedItem) {
                is DumbScenario -> startDumbScenario(scenario)
                is Scenario -> mediaProjectionRequest.showMediaProjectionWarning(
                    forceEntireScreen = scenarioViewModel.isEntireScreenCaptureForced(),
                    onSuccess = { resultCode, data -> startSmartScenario(resultCode, data, scenario) },
                    onFailure = { showProjectionDeniedToast() },
                    onError = { showUnsupportedDeviceDialog() },
                )
            }
        }
    }

    /**
     * Some devices messes up too much with Android.
     * Display a dialog in those cases and stop the application.
     */
    private fun showUnsupportedDeviceDialog() {
        isUnsupportedDeviceDialogVisible = true
    }

    private fun startDumbScenario(scenario: DumbScenario) {
        handleScenarioStartResult(scenarioViewModel.loadDumbScenario(scenario))
    }

    private fun startSmartScenario(resultCode: Int, data: Intent, scenario: Scenario) {
        handleScenarioStartResult(scenarioViewModel.loadSmartScenario(resultCode, data, scenario))
    }

    private fun handleScenarioStartResult(result: Boolean) {
        if (result) finish()
        else Toast.makeText(this, R.string.toast_denied_foreground_permission, Toast.LENGTH_SHORT).show()
    }

    private fun showProjectionDeniedToast() {
        Toast.makeText(this, R.string.toast_denied_screen_sharing_permission, Toast.LENGTH_SHORT).show()
    }
}
