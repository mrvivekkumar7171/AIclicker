package com.thesoftmax.aiclicker.core.common.revenue.data.credits

import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig

data class CreditStatus(
    val availableCredits: Int = 0,
    val earliestExpiryMs: Long? = null,
    val adFreeUntilMs: Long = 0L,
    val isAdFreeActive: Boolean = false,
    val adsWatchedIn12h: Int = 0,
    val maxAdsPer12h: Int = AppConfig.MAX_ADS_PER_WINDOW,
    val windowResetAtMs: Long? = null,
    val cooldownRemainingMs: Long = 0L,
    val canWatchAd: Boolean = true,
)
