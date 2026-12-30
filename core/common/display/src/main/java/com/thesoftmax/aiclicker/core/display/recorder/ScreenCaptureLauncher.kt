package com.thesoftmax.aiclicker.core.display.recorder

import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionConfig
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.util.Log
import androidx.activity.result.ActivityResultLauncher
import androidx.core.content.ContextCompat

/**
 * Launch the system screen capture permission screen.
 *
 * @param forceEntireScreen true to prevent the user from selecting a single app to share, when supported.
 * @return false if the projection permission screen can't be displayed. There is no way to use the app then.
 */
fun ActivityResultLauncher<Intent>.launchScreenCapture(context: Context, forceEntireScreen: Boolean): Boolean {
    val projectionManager = ContextCompat.getSystemService(context, MediaProjectionManager::class.java) ?: return false

    // The component name defined in com.android.internal.R.string.config_mediaProjectionPermissionDialogComponent
    // specifying the dialog to start to request the permission is invalid on some devices (Chinese Honor6X Android 10).
    return try {
        Log.i(TAG, "Requesting MediaProjection")
        launch(projectionManager.createScreenCaptureIntentCompat(forceEntireScreen))
        true
    } catch (ex: Exception) {
        Log.e(TAG, "Can't start projection permission screen", ex)
        false
    }
}

/** @param forceEntireScreen true to prevent the user from selecting a single app to share, when supported. */
fun MediaProjectionManager.createScreenCaptureIntentCompat(forceEntireScreen: Boolean): Intent =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM && forceEntireScreen)
        createScreenCaptureIntent(MediaProjectionConfig.createConfigForDefaultDisplay())
    else createScreenCaptureIntent()

private const val TAG = "ScreenCaptureLauncher"
