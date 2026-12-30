package com.thesoftmax.aiclicker.feature.revenue.ui.purchase

import com.thesoftmax.aiclicker.feature.revenue.domain.ProModePurchaseState

/** @param check the progress and result of the last "check again" request. */
internal data class PurchaseProModeUiState(
    val purchase: ProModePurchaseState,
    val check: PurchaseCheckState,
)

internal enum class PurchaseCheckState {
    IDLE,
    CHECKING,
    /** Google Play didn't answer in time. */
    PLAY_UNREACHABLE,
    /** Google Play answered, but still doesn't deliver the purchase. */
    STILL_NOT_DELIVERED,
}
