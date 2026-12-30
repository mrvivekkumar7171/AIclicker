package com.thesoftmax.aiclicker.feature.revenue.ui.paywall

import com.thesoftmax.aiclicker.feature.revenue.domain.ProModePurchaseState

internal sealed interface PaywallUiState {

    /** Waiting for Google Play, or for the ad to be closed. */
    data object Loading : PaywallUiState

    /** The user must choose between the trial, an ad or the purchase. */
    data class NotPurchased(
        val trial: TrialButtonUiState,
        val ad: AdButtonUiState,
        val purchase: ProModePurchaseState,
    ) : PaywallUiState

    /** The user owns the pro mode, the paywall is not needed anymore. */
    data object Purchased : PaywallUiState

    /** The ad has been watched, the scenario will start. */
    data object AdWatched : PaywallUiState

    /** Nothing left to display, the paywall can be dismissed. */
    data object Finished : PaywallUiState
}

internal data class TrialButtonUiState(
    val durationMinutes: Int,
    val enabled: Boolean,
)

internal enum class AdButtonUiState {
    LOADING,
    READY,
    DISABLED,
    ERROR,
}
