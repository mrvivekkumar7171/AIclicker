package com.thesoftmax.aiclicker.core.common.permissions.domain.model

/** The step of the permissions flow waiting for the user. */
internal sealed interface PermissionFlowStep {

    /** The user must grant or deny the [permission]. */
    data class Request(val permission: Permission) : PermissionFlowStep

    /** The user has denied a mandatory permission and must acknowledge it. */
    data object MandatoryDenied : PermissionFlowStep
}
