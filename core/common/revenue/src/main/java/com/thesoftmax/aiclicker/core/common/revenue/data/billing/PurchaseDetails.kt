package com.thesoftmax.aiclicker.core.common.revenue.data.billing

import android.util.Log
import com.android.billingclient.api.Purchase
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.cache.CachedPurchase
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.cache.RevokedPurchase
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProPurchase
import org.json.JSONException

internal data class PurchaseDetails(
    val state: InAppPurchaseState = InAppPurchaseState.NOT_PURCHASED,
    /** True once Google Play answered the purchases query in this process. */
    val isSettled: Boolean = false,
    /** Purchase from Google Play in this process, or from the cache. */
    val purchase: ProPurchase? = null,
    val lastVerifiedMs: Long? = null,
    /** Set while the cached purchase is in its grace period. */
    val missingSinceMs: Long? = null,
    val revoked: RevokedPurchase? = null,
    /** True when the last acknowledgement attempt in this process failed. */
    val isAcknowledgeFailing: Boolean = false,
    /** True when the billing flow reported the product as owned, but its purchase was never found. */
    val isOwnedPurchaseNotFound: Boolean = false,
    /** True when the last purchases query in this process failed. */
    val isQueryFailing: Boolean = false,
)

internal fun Purchase.toProPurchase(): ProPurchase =
    ProPurchase(
        orderId = orderId?.takeIf { it.isNotEmpty() },
        purchaseTimeMs = purchaseTime.takeIf { it > 0 },
    )

internal fun CachedPurchase.toProPurchase(): ProPurchase? =
    try {
        Purchase(originalJson, signature).toProPurchase()
    } catch (ex: JSONException) {
        Log.w(TAG, "Can't parse cached purchase", ex)
        null
    }

private const val TAG = "PurchaseDetails"
