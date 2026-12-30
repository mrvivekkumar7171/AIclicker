package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent.applications

import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationInfo

/** State of the [ApplicationSelectionDialog]. The applications are sorted by name. */
data class ApplicationSelectionUiState(
    val applications: List<AndroidApplicationInfo>,
)
