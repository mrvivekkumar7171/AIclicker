package com.thesoftmax.aiclicker.core.display.internal.recorder

import android.app.Activity.RESULT_OK
import android.content.Intent
import androidx.activity.ComponentActivity

import com.thesoftmax.aiclicker.core.display.recorder.MediaProjectionRequest
import com.thesoftmax.aiclicker.core.display.recorder.ScreenCaptureRequest


internal class MediaProjectionRequestImpl : MediaProjectionRequest {

    private lateinit var screenCaptureRequest: ScreenCaptureRequest

    private var successListener: ((resultCode: Int, data: Intent) -> Unit)? = null
    private var failureListener: (() -> Unit)? = null

    override fun registerForActivityResult(activity: ComponentActivity) {
        screenCaptureRequest = ScreenCaptureRequest(activity, ::onResult)
    }

    override fun showMediaProjectionWarning(
        forceEntireScreen: Boolean,
        onSuccess: (resultCode: Int, data: Intent) -> Unit,
        onFailure: () -> Unit,
        onError: () -> Unit,
    ) {
        successListener = onSuccess
        failureListener = onFailure
        if (screenCaptureRequest.launch(forceEntireScreen)) return

        successListener = null
        failureListener = null
        onError()
    }

    private fun onResult(resultCode: Int, data: Intent?) {
        if (resultCode == RESULT_OK && data != null) {
            successListener?.invoke(resultCode, data)
        } else {
            failureListener?.invoke()
        }

        successListener = null
        failureListener = null
    }
}
