package com.thesoftmax.aiclicker.core.common.permissions.domain


import androidx.activity.ComponentActivity
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.Permission


/**
 * Requests a list of permissions to the user, one by one.
 * The steps of the flow are displayed by the PermissionDialogHost, that must be in the content of the activity.
 */
interface PermissionsController {

    fun startPermissionsUiFlow(
        activity: ComponentActivity,
        permissions: List<Permission>,
        onAllGranted: () -> Unit,
        onMandatoryDenied: (() -> Unit)? = null,
    )

    /**
     * Requests a single permission on the user demand: its dialog is shown even if it is optional and was already
     * requested before. Nothing is shown if it is already granted.
     */
    fun startPermissionUiFlow(activity: ComponentActivity, permission: Permission)

}
