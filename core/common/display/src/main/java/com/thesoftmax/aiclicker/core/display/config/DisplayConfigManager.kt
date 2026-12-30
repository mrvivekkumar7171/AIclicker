package com.thesoftmax.aiclicker.core.display.config

import android.content.Context

import com.thesoftmax.aiclicker.core.base.Dumpable

/**
 * Provides metrics for the screen such as orientation or display size.
 * In order for the metrics to be updated upon screen rotation, you must call [startMonitoring] first. Once the metrics
 * are no longer needed, call [stopMonitoring] to release all resources.
 */
interface DisplayConfigManager : Dumpable {

    /** The current configuration of the display. */
    val displayConfig: DisplayConfig

    /** Start the monitoring of the screen metrics. */
    fun startMonitoring(context: Context)

    /** Stop the monitoring of the screen metrics. All listeners will be unregistered. */
    fun stopMonitoring()

    /**
     * Register a new orientation listener.
     *
     * @param listener the listener to be registered.
     */
    fun addOrientationListener(listener: (Context) -> Unit)

    /** Unregister a previously registered listener. */
    fun removeOrientationListener(listener: (Context) -> Unit)
}
