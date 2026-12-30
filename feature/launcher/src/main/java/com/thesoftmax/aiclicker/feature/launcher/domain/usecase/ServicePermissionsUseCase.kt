package com.thesoftmax.aiclicker.feature.launcher.domain.usecase

import android.content.Context

import androidx.activity.ComponentActivity

import com.thesoftmax.aiclicker.core.base.data.AppComponentsProvider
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
        permissionsController.startPermissionUiFlow(activity, permission.toPermission())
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
