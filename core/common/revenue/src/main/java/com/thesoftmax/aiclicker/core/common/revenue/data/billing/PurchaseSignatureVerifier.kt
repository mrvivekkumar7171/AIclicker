package com.thesoftmax.aiclicker.core.common.revenue.data.billing

import javax.inject.Inject

internal class PurchaseSignatureVerifier @Inject constructor() {

    fun isValid(originalJson: String, signature: String?): Boolean =
        Security.verifyPurchase(originalJson, signature)
}
