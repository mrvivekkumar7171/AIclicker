package com.thesoftmax.aiclicker.core.common.revenue.domain.model

/** Purchase information for support requests. Never contains the purchase token. */
data class ProDiagnostics(
    /** Stable, non localized name of the [ProStatus]. */
    val status: String,
    val orderId: String?,
    val purchaseTimeMs: Long?,
    val lastVerifiedMs: Long?,
    val missingSinceMs: Long?,
    val revokedAtMs: Long?,
    val lastBillingIssue: String?,
    val installerPackageName: String?,
)
