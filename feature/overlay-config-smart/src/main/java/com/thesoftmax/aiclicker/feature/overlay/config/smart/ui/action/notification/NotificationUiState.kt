package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.notification

/** State of the [NotificationDialog]. */
data class NotificationUiState(
    val canBeSaved: Boolean,
    val name: String,
    val nameError: Boolean,
    val message: String,
    val messageError: Boolean,
    val importance: NotificationImportanceItem,
)
