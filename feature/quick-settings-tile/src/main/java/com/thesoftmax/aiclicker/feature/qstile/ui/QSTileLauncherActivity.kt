package com.thesoftmax.aiclicker.feature.qstile.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels

import com.thesoftmax.aiclicker.core.base.lifecycle.ActivityLifecycleTracker
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.permissions.ui.PermissionDialogHost
import com.thesoftmax.aiclicker.core.display.recorder.ScreenCaptureRequest

import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class QSTileLauncherActivity : ComponentActivity() {

    @Inject lateinit var activityLifecycleTracker: ActivityLifecycleTracker

    private val viewModel: QSTileLauncherViewModel by viewModels()

    private val screenCaptureRequest: ScreenCaptureRequest = ScreenCaptureRequest(this) { resultCode, data ->
        viewModel.onMediaProjectionResult(resultCode, data)
    }

    companion object {

        internal fun getStartIntent(context: Context, slot: Int): Intent =
            Intent(context, QSTileLauncherActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                .putExtra(EXTRA_TILE_SLOT, slot)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AiClickerTheme {
                QSTileLauncherScreen(
                    onScenarioStarted = ::onScenarioStarted,
                    onFinished = ::finish,
                    launchScreenCapture = screenCaptureRequest::launch,
                    viewModel = viewModel,
                )
                PermissionDialogHost()
            }
        }
    }

    /** The scenario would play over the application screens otherwise. */
    private fun onScenarioStarted() {
        activityLifecycleTracker.finishActivities(except = this)
        finish()
    }
}
