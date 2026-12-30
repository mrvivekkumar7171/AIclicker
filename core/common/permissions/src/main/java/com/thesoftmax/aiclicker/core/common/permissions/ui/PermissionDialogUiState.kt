package com.thesoftmax.aiclicker.core.common.permissions.ui

import androidx.annotation.StringRes

internal sealed interface PermissionDialogUiState {

    /** No permission flow is running. */
    data object Hidden : PermissionDialogUiState

    /** Explains why a permission is needed, and allows the user to request or deny it. */
    data class Request(
        @field:StringRes val titleRes: Int,
        @field:StringRes val descriptionRes: Int,
    ) : PermissionDialogUiState

    /** Tells the user that a mandatory permission was denied. */
    data object MandatoryDenied : PermissionDialogUiState
}
