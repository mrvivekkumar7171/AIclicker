package com.thesoftmax.aiclicker.core.common.intents.application

import android.content.Intent

/**
 * Resolves the activities of the applications installed on the device.
 *
 * The calls query the package manager and can be slow: avoid them on the main thread.
 */
interface AndroidApplicationsRepository {

    /** @return the label of the activity started by the intent, or null if no activity can handle it. */
    fun getApplicationLabel(intent: Intent): String?

    /** @return the info of the activity started by the intent, or null if no activity can handle it. */
    fun getApplicationInfo(intent: Intent): AndroidApplicationInfo?

    /** @return the info of all activities displayed in the Android launcher. */
    fun getLauncherApplicationsInfo(): List<AndroidApplicationInfo>
}
