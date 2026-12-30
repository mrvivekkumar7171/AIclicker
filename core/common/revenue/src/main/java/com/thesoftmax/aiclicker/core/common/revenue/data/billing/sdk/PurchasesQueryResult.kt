package com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk

import com.android.billingclient.api.Purchase

internal sealed interface PurchasesQueryResult {

    /** Google Play answered the query. A null [purchase] means the product is not owned. */
    data class Success(val purchase: Purchase?) : PurchasesQueryResult

    /** The query couldn't be completed, the ownership of the product is unknown. */
    data class Failure(val responseCode: Int, val debugMessage: String) : PurchasesQueryResult
}
