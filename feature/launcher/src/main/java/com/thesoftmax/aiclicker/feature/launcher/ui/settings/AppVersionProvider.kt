package com.thesoftmax.aiclicker.feature.launcher.ui.settings

import android.content.Context

import dagger.hilt.android.qualifiers.ApplicationContext

import javax.inject.Inject

class AppVersionProvider @Inject constructor(
    @param:ApplicationContext private val context: Context,
) {

    /** Formatted as "versionName - distribution - packageName". */
    fun getAppVersion(): String {
        val versionName = context.packageManager.getPackageInfo(context.packageName, 0).versionName
        return "$versionName - $APP_DISTRIBUTION - ${context.packageName}"
    }
}
