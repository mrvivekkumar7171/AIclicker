package com.thesoftmax.aiclicker.feature.revenue.ui.subscription

import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.AdState
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PlanType
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.SubscriptionPlan
import kotlin.math.ceil

internal enum class SubscriptionFeedback {
    RESTORED,
    NO_PURCHASES_FOUND,
    BILLING_UNAVAILABLE,
    PURCHASE_UNAVAILABLE,
    AD_LOAD_FAILED,
}

internal data class SubscriptionUiState(
    val creditStatus: CreditStatus = CreditStatus(),
    val plans: List<SubscriptionPlan> = emptyList(),
    val selectedPlanType: PlanType = PlanType.YEARLY,
    val isProUnlocked: Boolean = false,
    val adsState: AdState = AdState.NOT_INITIALIZED,
    val isRestoringPurchases: Boolean = false,
    val feedback: SubscriptionFeedback? = null,
) {
    val cooldownSecondsRemaining: Int
        get() = if (creditStatus.cooldownRemainingMs <= 0L) {
            0
        } else {
            ceil(creditStatus.cooldownRemainingMs / 1000.0).toInt()
        }

    val isAdLimitReached: Boolean
        get() = creditStatus.adsWatchedIn12h >= creditStatus.maxAdsPer12h

    val isAdLoading: Boolean
        get() = adsState == AdState.LOADING

    val canUseCreditsForDay: Boolean
        get() = !creditStatus.isAdFreeActive && creditStatus.availableCredits >= 2
}
