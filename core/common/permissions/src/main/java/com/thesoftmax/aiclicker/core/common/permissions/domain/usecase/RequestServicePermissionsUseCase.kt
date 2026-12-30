package com.thesoftmax.aiclicker.core.common.permissions.domain.usecase

import androidx.activity.ComponentActivity

import com.thesoftmax.aiclicker.core.base.data.AppComponentsProvider
import com.thesoftmax.aiclicker.core.common.permissions.domain.PermissionsController
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionAccessibilityService
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionOverlay
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionPostNotification

import javax.inject.Inject

/** Requests the permissions required to start the AI Clicker accessibility service and display its overlays. */
class RequestServicePermissionsUseCase @Inject constructor(
    private val appComponentsProvider: AppComponentsProvider,
    private val permissionsController: PermissionsController,
) {

    /**
     * @param isServiceRunning tells if the accessibility service is already started.
     * @param onAllGranted called once all mandatory permissions are granted.
     * @param onMandatoryDenied called if the user denies a mandatory permission.
     */
    operator fun invoke(
        activity: ComponentActivity,
        isServiceRunning: () -> Boolean,
        onAllGranted: () -> Unit,
        onMandatoryDenied: (() -> Unit)? = null,
    ) {
        permissionsController.startPermissionsUiFlow(
            activity = activity,
            permissions = listOf(
                PermissionOverlay(),
                PermissionAccessibilityService(
                    componentName = appComponentsProvider.aiClickerServiceComponentName,
                    isServiceRunning = isServiceRunning,
                ),
                PermissionPostNotification(optional = true),
            ),
            onAllGranted = onAllGranted,
            onMandatoryDenied = onMandatoryDenied,
        )
    }
}
