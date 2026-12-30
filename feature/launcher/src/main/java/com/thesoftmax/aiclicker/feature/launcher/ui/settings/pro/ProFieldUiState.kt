package com.thesoftmax.aiclicker.feature.launcher.ui.settings.pro

import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProStatus

/** State of the Pro field of the settings. */
data class ProFieldUiState(
    val status: ProStatus,
    val check: ProCheckState,
)

/** Progress and result of the last "check again" request. */
enum class ProCheckState {
    IDLE,
    CHECKING,
    /** Google Play didn't answer in time. */
    PLAY_UNREACHABLE,
    /** Google Play answered, but still doesn't report the purchase. */
    STILL_NOT_FOUND,
}

/** True when Google Play doesn't report a purchase the user is supposed to own. */
internal fun ProStatus.isPurchaseMissing(): Boolean =
    this is ProStatus.GracePeriod || this is ProStatus.Revoked || this is ProStatus.OwnedNotDelivered
