package com.thesoftmax.aiclicker.feature.overlay.config.smart.utils

import android.content.Intent

import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationInfo
import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationsRepository

/** Resolves the intents with the applications set by the test, by the component of the intent. */
internal class TestAndroidApplicationsRepository : AndroidApplicationsRepository {

    var testApplications: List<AndroidApplicationInfo> = emptyList()

    override fun getApplicationLabel(intent: Intent): String? =
        getApplicationInfo(intent)?.name

    override fun getApplicationInfo(intent: Intent): AndroidApplicationInfo? =
        testApplications.find { it.componentName == intent.component }

    override fun getLauncherApplicationsInfo(): List<AndroidApplicationInfo> =
        testApplications
}
