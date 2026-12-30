@file:Suppress("DEPRECATION")

package com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk

import com.android.billingclient.api.ProductDetails


internal sealed class InAppProduct {

    abstract val productDetails: Any

    abstract val title: String
    abstract val description: String
    abstract val price: String

    data class Modern(override val productDetails: ProductDetails): InAppProduct() {
        override val title: String = productDetails.title
        override val description = productDetails.description
        override val price: String= productDetails.oneTimePurchaseOfferDetails?.formattedPrice ?: ""
    }

    data class Debug(
        override val productDetails: Any = Unit,
        override val title: String = "Test Product",
        override val description: String = "Test description",
        override val price: String = "4.99€",
    ) : InAppProduct()
}

internal fun ProductDetails.toInAppProduct(): InAppProduct =
    InAppProduct.Modern(this)
