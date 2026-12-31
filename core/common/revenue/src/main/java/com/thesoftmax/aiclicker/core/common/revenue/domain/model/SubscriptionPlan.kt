package com.thesoftmax.aiclicker.core.common.revenue.domain.model

enum class PlanType {
    LIFETIME,
    YEARLY,
    MONTHLY,
    WEEKLY,
}

data class SubscriptionPlan(
    val productId: String,
    val planType: PlanType,
    val title: String,
    val description: String,
    val formattedPrice: String,
    val billingPeriod: String?,
    val hasFreeTrial: Boolean,
    val trialLabel: String?,
    val offerToken: String?,
    val productDetails: Any?,
    val isSubscription: Boolean,
    val priceAmountMicros: Long? = null,
    val priceCurrencyCode: String? = null,
)

sealed interface RestorePurchaseResult {
    data object Restored : RestorePurchaseResult
    data object NoPurchasesFound : RestorePurchaseResult
    data object Unavailable : RestorePurchaseResult
}
