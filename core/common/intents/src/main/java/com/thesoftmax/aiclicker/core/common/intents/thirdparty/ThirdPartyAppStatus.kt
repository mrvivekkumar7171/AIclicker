package com.thesoftmax.aiclicker.core.common.intents.thirdparty

import android.content.Intent

import com.thesoftmax.aiclicker.core.common.permissions.domain.model.Permission

/** Tells if a third party application can be used, and what is needed to fix it when it can't. */
sealed interface ThirdPartyAppStatus {

    /** Nothing known prevents the application from being used. */
    data object Ready : ThirdPartyAppStatus

    /** @param packageName the package of the application to install. */
    data class NotInstalled(val packageName: String) : ThirdPartyAppStatus

    /** @param permission the permission to grant to AI Clicker to use the application. */
    data class MissingPermission(val permission: Permission) : ThirdPartyAppStatus

    /**
     * The application is configured to refuse the requests of the others.
     * @param settingsIntent starts the activity allowing the user to change it.
     */
    data class ExternalAccessDisabled(val settingsIntent: Intent) : ThirdPartyAppStatus
}
