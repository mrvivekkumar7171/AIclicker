package com.thesoftmax.aiclicker.feature.qstile.ui.binding

import android.app.StatusBarManager
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.drawable.Icon
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi

import com.thesoftmax.aiclicker.feature.qstile.R

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Ask the system to add the tile to the Quick Settings panel. The system shows nothing if the tile is already there.
 *
 * The tile component is enabled asynchronously once its slot is bound, and the system refuses a disabled one: wait
 * for it first. A slot unbound then bound again keeps its place in the panel, but SystemUI only shows it again once
 * it has received the package change: asked before, it offers to add a tile that is already there.
 */
@RequiresApi(Build.VERSION_CODES.TIRAMISU)
internal suspend fun requestAddTileService(context: Context, componentName: ComponentName, label: String) {
    val isEnabled = withTimeoutOrNull(COMPONENT_ENABLED_TIMEOUT) {
        withContext(Dispatchers.IO) {
            while (!context.packageManager.isComponentEnabled(componentName)) delay(COMPONENT_ENABLED_POLL_DELAY)
        }
    } != null

    if (!isEnabled) {
        Log.w(TAG, "Tile component $componentName is still disabled, can't request its addition")
        return
    }
    delay(SYSTEM_UI_PACKAGE_CHANGE_DELAY)

    context.getSystemService(StatusBarManager::class.java).requestAddTileService(
        componentName,
        label,
        Icon.createWithResource(context, R.drawable.ic_action_click),
        context.mainExecutor,
    ) { result -> Log.i(TAG, "Add tile $componentName request result: $result") }
}

private fun PackageManager.isComponentEnabled(componentName: ComponentName): Boolean =
    getComponentEnabledSetting(componentName) == PackageManager.COMPONENT_ENABLED_STATE_ENABLED

private val COMPONENT_ENABLED_TIMEOUT = 2.seconds
private val COMPONENT_ENABLED_POLL_DELAY = 50.milliseconds
/** The package change broadcast is sent 1s after the change. */
private val SYSTEM_UI_PACKAGE_CHANGE_DELAY = 1000.milliseconds

private const val TAG = "AddTileRequest"
