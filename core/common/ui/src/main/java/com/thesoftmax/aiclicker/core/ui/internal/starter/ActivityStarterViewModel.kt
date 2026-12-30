package com.thesoftmax.aiclicker.core.ui.internal.starter

import android.content.Context
import android.util.Log

import androidx.annotation.MainThread
import androidx.lifecycle.ViewModel

import com.thesoftmax.aiclicker.core.base.extensions.safeStartActivity
import com.thesoftmax.aiclicker.core.ui.navigation.ActivityStarterDestination

/**
 * Scoped to the entry of the [ActivityStarterDestination]: the entry can leave the composition and come back while
 * being in the back stack, the Activity must not be started again then.
 */
internal class ActivityStarterViewModel : ViewModel() {

    private var isStartRequested: Boolean = false

    @MainThread
    fun startActivityOnce(context: Context, destination: ActivityStarterDestination) {
        if (isStartRequested) return
        isStartRequested = true

        if (context.safeStartActivity(destination.intent)) return

        val fallback = destination.fallbackIntent
        if (fallback != null && context.safeStartActivity(fallback)) return

        Log.e(TAG, "Can't start any of the activities")
    }
}

private const val TAG = "ActivityStarterViewModel"
