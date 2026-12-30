package com.thesoftmax.aiclicker.core.common.quality.ui

internal sealed interface AccessibilityTroubleshootingUiState {

    /** No troubleshooting flow is running. */
    data object Hidden : AccessibilityTroubleshootingUiState

    /** Explains the accessibility permission issues to the user. */
    data object Visible : AccessibilityTroubleshootingUiState
}
