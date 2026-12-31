package com.thesoftmax.aiclicker.core.common.revenue.config

object AppConfig {
    const val PRODUCT_LIFETIME = "aiclicker_pro_lifetime"
    const val PRODUCT_SUB_YEARLY = "aiclicker_pro_yearly"
    const val PRODUCT_SUB_MONTHLY = "aiclicker_pro_monthly"
    const val PRODUCT_SUB_WEEKLY = "aiclicker_pro_weekly"

    const val BASE_PLAN_YEARLY = "yearly-base"
    const val BASE_PLAN_MONTHLY = "monthly-base"
    const val BASE_PLAN_WEEKLY = "weekly-base"
    const val OFFER_FREE_TRIAL = "trial-7d"

    const val CREDITS_REQUIRED_FOR_DAY = 2
    const val CREDIT_EXPIRY_MS = 7L * 24L * 60L * 60L * 1000L
    const val AD_FREE_PASS_DURATION_MS = 24L * 60L * 60L * 1000L
    const val MAX_ADS_PER_WINDOW = 4
    const val AD_WINDOW_DURATION_MS = 12L * 60L * 60L * 1000L
    const val AD_COOLDOWN_MS = 10_000L

    val ALL_SUBSCRIPTION_PRODUCT_IDS: List<String> = listOf(
        PRODUCT_SUB_YEARLY,
        PRODUCT_SUB_MONTHLY,
        PRODUCT_SUB_WEEKLY,
    )

    const val FALLBACK_PRICE_LIFETIME = "Unavailable"
    const val FALLBACK_PRICE_YEARLY = "Unavailable"
    const val FALLBACK_PRICE_MONTHLY = "Unavailable"
    const val FALLBACK_PRICE_WEEKLY = "Unavailable"
}
