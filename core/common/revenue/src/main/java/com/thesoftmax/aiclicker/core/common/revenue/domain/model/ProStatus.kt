package com.thesoftmax.aiclicker.core.common.revenue.domain.model

/** State of the Pro purchase, including the Google Play billing corner cases. Timestamps are epoch milliseconds. */
sealed interface ProStatus {

    /** Pro owned and confirmed by Google Play in this process. */
    data class Verified(val purchase: ProPurchase?) : ProStatus

    /** Pro owned according to the cache, Google Play didn't answer yet in this process. */
    data class Cached(val purchase: ProPurchase?, val lastVerifiedMs: Long?) : ProStatus

    /** Google Play reports the purchase as missing, but the cache keeps Pro active until [graceEndMs]. */
    data class GracePeriod(
        val purchase: ProPurchase?,
        val lastVerifiedMs: Long?,
        val missingSinceMs: Long,
        val graceEndMs: Long,
        val isInstalledFromPlay: Boolean,
    ) : ProStatus

    /**
     * A previous purchase was revoked after the grace period. Can be a Play cache issue as well as a refund.
     * [price] is null when the product can't be purchased.
     */
    data class Revoked(
        val purchase: ProPurchase?,
        val revokedAtMs: Long,
        val price: String?,
        val isInstalledFromPlay: Boolean,
    ) : ProStatus

    /** Google Play waits for the payment to be completed. */
    data object PaymentPending : ProStatus

    /** Purchased, but not acknowledged yet. Google Play refunds purchases left unacknowledged for ~3 days. */
    data class Finalizing(val purchase: ProPurchase?, val isAcknowledgeFailing: Boolean) : ProStatus

    /** The billing flow reported the product as owned, but Google Play never delivered its purchase. */
    data class OwnedNotDelivered(val isInstalledFromPlay: Boolean) : ProStatus

    /** The product can't be purchased. [isVerifying] is true while Google Play didn't answer yet in this process. */
    data class BillingUnavailable(val isVerifying: Boolean) : ProStatus

    /** Google Play returned a purchase that couldn't be verified. */
    data object Error : ProStatus

    data class NotPurchased(val price: String) : ProStatus
}

data class ProPurchase(
    val orderId: String?,
    val purchaseTimeMs: Long?,
)
