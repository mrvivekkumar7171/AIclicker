package com.thesoftmax.aiclicker.core.common.revenue.data.billing.cache

internal interface PurchaseCache {
    suspend fun get(): CachedPurchase?
    /** Saves a purchase confirmed by Google Play. Resets the missing timestamp and removes the revoked purchase. */
    suspend fun save(originalJson: String, signature: String, verifiedAtMs: Long)
    suspend fun setMissingSince(timestampMs: Long)
    /** Removes the cached purchase only, the revoked purchase is kept. */
    suspend fun clear()

    suspend fun getRevoked(): RevokedPurchase?
    /** Removes the cached purchase and keeps [revoked] in its place. */
    suspend fun revoke(revoked: RevokedPurchase)
}
