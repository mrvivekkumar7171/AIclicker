package com.thesoftmax.aiclicker.feature.revenue.ui.paywall

internal sealed interface PaywallUiState {
    data object Loading : PaywallUiState

    data class Ready(
        val creditsEarned: Int,
        val creditsRequired: Int,
        val adsWatchedIn12h: Int,
        val maxAdsPer12h: Int,
    ) : PaywallUiState

    data class Cooldown(
        val remainingSeconds: Int,
        val creditsEarned: Int,
        val creditsRequired: Int,
    ) : PaywallUiState

    data class LimitReached(
        val adsWatchedIn12h: Int,
        val maxAdsPer12h: Int,
    ) : PaywallUiState

    data class CreditEarned(
        val creditsEarned: Int,
        val creditsRequired: Int,
        val cooldownSeconds: Int,
        val limitReached: Boolean,
    ) : PaywallUiState

    data class Error(
        val creditsEarned: Int,
        val creditsRequired: Int,
    ) : PaywallUiState

    data object AdFreeActivated : PaywallUiState

    data object Finished : PaywallUiState
}
