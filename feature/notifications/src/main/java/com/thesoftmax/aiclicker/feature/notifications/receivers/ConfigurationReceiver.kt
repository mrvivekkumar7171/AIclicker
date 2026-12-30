package com.thesoftmax.aiclicker.feature.notifications.receivers

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.res.Configuration
import android.util.Log

import androidx.core.os.ConfigurationCompat

import com.thesoftmax.aiclicker.core.base.SafeBroadcastReceiver


/** Notifies of the configuration changes affecting the notification content: night mode and language. */
internal class ConfigurationReceiver(
    private val onNightModeChanged: (context: Context, isNightMode: Boolean) -> Unit,
    private val onLocalesChanged: (context: Context) -> Unit,
): SafeBroadcastReceiver(IntentFilter(Intent.ACTION_CONFIGURATION_CHANGED)) {

    var isNightModeEnabled: Boolean = false
        private set
        get() {
            if (!isRegistered) throw IllegalStateException("Can't get night mode value, listener is not registered")
            return field
        }

    private var localeTags: String? = null

    override fun onRegistered(context: Context) {
        isNightModeEnabled = context.isNightModeEnabled()
        localeTags = context.localeTags()
    }

    override fun onUnregistered() {
        isNightModeEnabled = false
        localeTags = null
    }

    override fun onReceive(context: Context, intent: Intent) {
        val newLocaleTags = context.localeTags()
        if (localeTags != newLocaleTags) {
            Log.i(TAG, "Locales changed, locales=$newLocaleTags")

            localeTags = newLocaleTags
            // The night mode value is read again by the rebuild, no need to notify it separately
            isNightModeEnabled = context.isNightModeEnabled()
            onLocalesChanged(context)
            return
        }

        val newIsNightModeEnabled = context.isNightModeEnabled()
        if (isNightModeEnabled == newIsNightModeEnabled) return

        Log.i(TAG, "Ui mode changed, isNightModeEnabled=${newIsNightModeEnabled}")

        isNightModeEnabled = newIsNightModeEnabled
        onNightModeChanged(context, newIsNightModeEnabled)
    }
}

private fun Context.isNightModeEnabled(): Boolean =
    resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES

private fun Context.localeTags(): String =
    ConfigurationCompat.getLocales(resources.configuration).toLanguageTags()

private const val TAG = "ConfigurationReceiver"
