package com.thesoftmax.aiclicker.feature.launcher.domain.usecase

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings

import androidx.activity.ComponentActivity
import androidx.core.net.toUri

import com.thesoftmax.aiclicker.core.base.data.AppComponentsProvider
import com.thesoftmax.aiclicker.core.base.data.getNotificationSettingsIntent
import com.thesoftmax.aiclicker.core.common.accessibility.domain.LocalAccessibilityServiceConnection
import com.thesoftmax.aiclicker.core.common.permissions.domain.PermissionsController
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.Permission
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionAccessibilityService
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionOverlay
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionPostNotification

import dagger.hilt.android.qualifiers.ApplicationContext

import javax.inject.Inject

/** The permissions used by AI Clicker to run the scenarios. */
enum class ServicePermission {
    OVERLAY,
    ACCESSIBILITY_SERVICE,
    NOTIFICATION,
}

data class ServicePermissionState(
    val permission: ServicePermission,
    val isGranted: Boolean,
)

/** Reads the state of the [ServicePermission]s, and requests them on the user demand. */
class ServicePermissionsUseCase @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val appComponentsProvider: AppComponentsProvider,
    private val serviceConnection: LocalAccessibilityServiceConnection,
    private val permissionsController: PermissionsController,
) {

    /** The permissions states can change outside of the application: call it again when it comes back. */
    fun getStates(): List<ServicePermissionState> =
        ServicePermission.entries.map { permission ->
            ServicePermissionState(
                permission = permission,
                isGranted = permission.toPermission().checkIfGranted(context),
            )
        }

    fun request(activity: ComponentActivity, permission: ServicePermission) {
        val model = permission.toPermission()
        if (!model.checkIfGranted(context)) {
            permissionsController.startPermissionUiFlow(activity, model)
            return
        }

        val intent = when (permission) {
            ServicePermission.OVERLAY -> Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                "package:${context.packageName}".toUri(),
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_HISTORY)

            ServicePermission.ACCESSIBILITY_SERVICE -> Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_HISTORY)
                val showArgs = appComponentsProvider.aiClickerServiceComponentName.flattenToString()
                val bundle = Bundle().apply {
                    putString(EXTRA_ACCESSIBILITY_FRAGMENT_ARG_KEY, showArgs)
                }
                putExtra(EXTRA_ACCESSIBILITY_FRAGMENT_ARG_KEY, showArgs)
                putExtra(EXTRA_SHOW_ACCESSIBILITY_FRAGMENT_ARGUMENTS, bundle)
            }

            ServicePermission.NOTIFICATION ->
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) getNotificationSettingsIntent()
                else null
        } ?: return

        try {
            activity.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
        }
    }

    private fun ServicePermission.toPermission(): Permission =
        when (this) {
            ServicePermission.OVERLAY -> PermissionOverlay()
            ServicePermission.ACCESSIBILITY_SERVICE -> PermissionAccessibilityService(
                componentName = appComponentsProvider.aiClickerServiceComponentName,
                isServiceRunning = serviceConnection::isServiceStarted,
            )
            ServicePermission.NOTIFICATION -> PermissionPostNotification(optional = true)
        }
}

private const val EXTRA_ACCESSIBILITY_FRAGMENT_ARG_KEY = ":settings:fragment_args_key"
private const val EXTRA_SHOW_ACCESSIBILITY_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args"
