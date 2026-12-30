package com.thesoftmax.aiclicker.core.common.revenue.data.billing.cache

import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProPurchase

/** Last purchase confirmed by Google Play, kept to survive Play services failures. */
internal data class CachedPurchase(
    val originalJson: String,
    val signature: String,
    /** First time Google Play reported the product as not owned since it was last confirmed. */
    val missingSinceMs: Long?,
    /** Last time Google Play confirmed the purchase. Null for purchases cached before it was stored. */
    val lastVerifiedMs: Long? = null,
)

/** Kept after the cached purchase was revoked, until a purchase is found again. */
internal data class RevokedPurchase(
    val purchase: ProPurchase,
    val revokedAtMs: Long,
)
