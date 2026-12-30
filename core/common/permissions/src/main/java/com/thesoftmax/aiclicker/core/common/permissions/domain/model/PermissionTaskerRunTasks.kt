package com.thesoftmax.aiclicker.core.common.permissions.domain.model

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.provider.Settings

import androidx.core.content.ContextCompat
import androidx.core.net.toUri

/**
 * Allows AI Clicker to run the Tasker tasks.
 * Declared by Tasker, so it can't be granted while it is not installed. Runtime permission since Tasker 6.1.
 */
data class PermissionTaskerRunTasks(
    private val optional: Boolean = false,
) : Permission.Dangerous(optional) {

    override val permissionString: String
        get() = "net.dinglisch.android.tasker.PERMISSION_RUN_TASKS"

    override fun getFallbackSettingsIntent(context: Context): Intent =
        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, "package:${context.packageName}".toUri())
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

    override fun isGranted(context: Context): Boolean =
        ContextCompat.checkSelfPermission(context, permissionString) == PackageManager.PERMISSION_GRANTED
}
