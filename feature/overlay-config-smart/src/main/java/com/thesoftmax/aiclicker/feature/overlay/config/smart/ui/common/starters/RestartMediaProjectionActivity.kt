package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.starters

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

import com.thesoftmax.aiclicker.core.base.lifecycle.ActivityLifecycleTracker
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.display.recorder.MediaProjectionRequest
import com.thesoftmax.aiclicker.core.ui.errors.NoMediaProjectionDialog
import com.thesoftmax.aiclicker.core.ui.navigation.ActivityStarterDestination
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class RestartMediaProjectionActivity : AppCompatActivity() {

    companion object {

        internal fun getStartIntent(context: Context): Intent =
            Intent(context, RestartMediaProjectionActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
    }

    private val viewModel: RestartMediaProjectionViewModel by viewModels()

    @Inject lateinit var overlayBackStack: OverlayBackStack
    @Inject lateinit var activityLifecycleTracker: ActivityLifecycleTracker

    /** The result launcher for the projection permission dialog. */
    private val mediaProjectionRequest: MediaProjectionRequest = MediaProjectionRequest()

    private var isUnsupportedDeviceDialogVisible by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AiClickerTheme {
                if (isUnsupportedDeviceDialogVisible) NoMediaProjectionDialog(onDismissed = ::finishActivity)
            }
        }

        val forceEntireScreen = viewModel.isEntireScreenCaptureForced()
        logEvent("projection requested forceEntireScreen=$forceEntireScreen")

        mediaProjectionRequest.registerForActivityResult(this)
        mediaProjectionRequest.showMediaProjectionWarning(
            forceEntireScreen = forceEntireScreen,
            onSuccess = { resultCode, data -> restartScreenRecord(resultCode, data) },
            onFailure = { showProjectionDeniedToast() },
            onError = { showUnsupportedDeviceDialog() },
        )
    }

    // "Can't start activity that is not stopped" platform crashes happen while this activity waits for the projection
    // result. Those events help to understand what moves the activity to the background in the meantime: a system
    // projection screen on top of the task means the system hid it, this activity on top means the user left.
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        logEvent("new intent")
    }

    override fun onStop() {
        super.onStop()
        if (!isFinishing) logEvent("stopped with task top=${getTaskTopActivityName()}")
    }

    // TaskInfo.taskId is API 29+, and getTaskInfo throws if the task is removed while iterating.
    private fun getTaskTopActivityName(): String? {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) return null

        return runCatching {
            getSystemService(ActivityManager::class.java)?.appTasks
                ?.firstNotNullOfOrNull { appTask -> appTask.taskInfo?.takeIf { it.taskId == taskId } }
                ?.topActivity?.shortClassName
        }.getOrNull()
    }

    private fun logEvent(event: String) {
        activityLifecycleTracker.onCustomEvent(this, event)
    }

    private fun finishActivity() {
        // Nothing is popped if the user already went back with the menu
        overlayBackStack.popUpTo(inclusive = true) { it is ActivityStarterDestination }
        finish()
    }

    private fun restartScreenRecord(resultCode: Int, data: Intent) {
        Log.i(TAG, "Media projection permission granted, restart recording")
        logEvent("projection granted")
        viewModel.restartScreenRecord(resultCode, data)
        finishActivity()
    }

    private fun showProjectionDeniedToast() {
        Log.i(TAG, "Media projection permission rejected")
        logEvent("projection denied")
        Toast.makeText(this, R.string.toast_denied_screen_sharing_permission, Toast.LENGTH_SHORT).show()
        finishActivity()
    }

    private fun showUnsupportedDeviceDialog() {
        logEvent("projection unsupported")
        isUnsupportedDeviceDialogVisible = true
    }
}

private const val TAG = "RequestMediaProjectionActivity"