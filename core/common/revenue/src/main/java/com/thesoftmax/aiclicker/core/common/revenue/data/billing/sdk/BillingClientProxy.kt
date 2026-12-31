package com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk

import android.app.Activity
import android.content.Context
import android.util.Log
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.android.billingclient.api.acknowledgePurchase
import com.android.billingclient.api.queryProductDetails
import com.android.billingclient.api.queryPurchasesAsync
import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PlanType
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.SubscriptionPlan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

internal class BillingClientProxy(
    context: Context,
    private val inAppProductId: String,
    private val subscriptionProductIds: List<String> = emptyList(),
    private val onPurchaseStateFromUiFlow: (Purchase?) -> Unit,
    private val onAlreadyOwnedFromUiFlow: () -> Unit,
) {

    private val allProductIds: Set<String> = buildSet {
        add(inAppProductId)
        addAll(subscriptionProductIds)
    }

    internal val client = BillingClient.newBuilder(context)
        .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
        .enableAutoServiceReconnection()
        .setListener { result, purchases ->
            billingUiFlowResultListener?.invoke(
                result,
                purchases?.findMatchingPurchase(allProductIds),
            )
        }
        .build()

    private var billingUiFlowResultListener: ((BillingResult, Purchase?) -> Unit)? = null

    fun launchBillingFlow(activity: Activity, product: InAppProduct): StateFlow<BillingUiFlowState> =
        when (product) {
            is InAppProduct.Modern -> launchBillingFlowInternal(
                activity = activity,
                productDetails = product.productDetails,
                offerToken = null,
            )
            else -> throw IllegalStateException("Can't start flow for debug values")
        }

    fun launchPlanBillingFlow(activity: Activity, plan: SubscriptionPlan): StateFlow<BillingUiFlowState> {
        val details = plan.productDetails as? ProductDetails
            ?: return MutableStateFlow(BillingUiFlowState.NOT_VISIBLE_CANNOT_SHOW)
        val offerToken = if (plan.isSubscription) plan.offerToken else null
        return launchBillingFlowInternal(activity, details, offerToken)
    }

    private fun launchBillingFlowInternal(
        activity: Activity,
        productDetails: ProductDetails,
        offerToken: String?,
    ): StateFlow<BillingUiFlowState> {
        val billingUiFlowState = MutableStateFlow(BillingUiFlowState.NOT_VISIBLE_CANNOT_SHOW)

        billingUiFlowResultListener = { result, purchase ->
            when (result.responseCode) {
                BillingClient.BillingResponseCode.OK -> {
                    Log.i(TAG, "onPurchasesUpdated: OK")
                    billingUiFlowState.value = BillingUiFlowState.NOT_VISIBLE
                    onPurchaseStateFromUiFlow(purchase)
                }
                BillingClient.BillingResponseCode.USER_CANCELED -> {
                    Log.i(TAG, "onPurchasesUpdated: User canceled. ${result.toLogString()}")
                    billingUiFlowState.value = BillingUiFlowState.NOT_VISIBLE
                }
                BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED -> {
                    Log.i(TAG, "onPurchasesUpdated: Item already owned. ${result.toLogString()}")
                    billingUiFlowState.value = BillingUiFlowState.NOT_VISIBLE_ALREADY_OWNED
                    onAlreadyOwnedFromUiFlow()
                }
                BillingClient.BillingResponseCode.DEVELOPER_ERROR -> {
                    Log.e(TAG, "onPurchasesUpdated: Developer error. ${result.toLogString()}")
                    billingUiFlowState.value = BillingUiFlowState.NOT_VISIBLE_ERROR
                }
                else -> {
                    Log.d(TAG, "onPurchasesUpdated: Error ${result.toLogString()}")
                    billingUiFlowState.value = BillingUiFlowState.NOT_VISIBLE_ERROR
                }
            }
            billingUiFlowResultListener = null
        }

        Log.i(TAG, "Launch PlayStore billing ui flow")

        val startResult = client.launchBillingFlow(
            activity,
            billingFlowQueryParams(productDetails, offerToken),
        )

        if (startResult.responseCode == BillingClient.BillingResponseCode.OK) {
            billingUiFlowState.value = BillingUiFlowState.VISIBLE
        } else {
            Log.e(TAG, "Error while starting billing flow. ${startResult.toLogString()}")
        }

        return billingUiFlowState
    }

    suspend fun fetchInAppPurchases(): PurchasesQueryResult {
        Log.i(TAG, "Refreshing purchases")

        val inAppResult = client.queryPurchasesAsync(purchasesQueryParams(BillingClient.ProductType.INAPP))
        val inAppOk = inAppResult.billingResult.responseCode == BillingClient.BillingResponseCode.OK

        val subsResult = if (subscriptionProductIds.isNotEmpty()) {
            client.queryPurchasesAsync(purchasesQueryParams(BillingClient.ProductType.SUBS))
        } else {
            null
        }
        val subsOk = subsResult == null || subsResult.billingResult.responseCode == BillingClient.BillingResponseCode.OK

        if (!inAppOk && !subsOk) {
            val failure = inAppResult.billingResult
            Log.w(TAG, "fetchInAppPurchases error: ${failure.toLogString()}")
            return PurchasesQueryResult.Failure(
                responseCode = failure.responseCode,
                debugMessage = failure.debugMessage,
            )
        }

        val combinedPurchases = buildList {
            if (inAppOk) addAll(inAppResult.purchasesList)
            if (subsResult != null && subsOk) addAll(subsResult.purchasesList)
        }

        val purchase = combinedPurchases.findMatchingPurchase(allProductIds)
        Log.i(TAG, "fetchInAppPurchases: OK, purchase ${if (purchase != null) "found" else "not found"}")

        return PurchasesQueryResult.Success(purchase)
    }

    suspend fun fetchInAppProductDetails(): Pair<Boolean, InAppProduct?> {
        Log.i(TAG, "Refreshing product details")

        val (billingResult, product) = fetchInAppProductDetailsCompat()
            ?: return (false to null)

        when (billingResult.responseCode) {
            BillingClient.BillingResponseCode.OK -> {
                Log.i(TAG, "fetchInAppProductDetails OK")
                if (product == null) Log.e(TAG, "fetchInAppProductDetails: Null or empty ProductDetails.")
                return ((product != null) to product)
            }
            BillingClient.BillingResponseCode.USER_CANCELED ->
                Log.i(TAG, "fetchInAppProductDetails: ${billingResult.toLogString()}")
            BillingClient.BillingResponseCode.SERVICE_DISCONNECTED,
            BillingClient.BillingResponseCode.SERVICE_UNAVAILABLE,
            BillingClient.BillingResponseCode.BILLING_UNAVAILABLE,
            BillingClient.BillingResponseCode.ITEM_UNAVAILABLE,
            BillingClient.BillingResponseCode.DEVELOPER_ERROR,
            BillingClient.BillingResponseCode.ERROR ->
                Log.e(TAG, "fetchInAppProductDetails: ${billingResult.toLogString()}")
            else -> Log.wtf(TAG, "fetchInAppProductDetails: ${billingResult.toLogString()}")
        }

        return (false to product)
    }

    suspend fun fetchAllPlans(): List<SubscriptionPlan> {
        val plans = mutableListOf<SubscriptionPlan>()

        val inAppResult = client.queryProductDetails(
            productDetailsQueryParams(listOf(inAppProductId), BillingClient.ProductType.INAPP)
        )
        if (inAppResult.billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
            inAppResult.productDetailsList
                ?.firstOrNull { it.productId == inAppProductId }
                ?.toLifetimePlan()
                ?.let(plans::add)
        } else {
            Log.w(TAG, "fetchAllPlans INAPP error: ${inAppResult.billingResult.toLogString()}")
        }

        if (subscriptionProductIds.isNotEmpty()) {
            val subsResult = client.queryProductDetails(
                productDetailsQueryParams(subscriptionProductIds, BillingClient.ProductType.SUBS)
            )
            if (subsResult.billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                subsResult.productDetailsList
                    ?.mapNotNull { it.toSubscriptionPlan() }
                    ?.sortedBy { it.planType.ordinal }
                    ?.let(plans::addAll)
            } else {
                Log.w(TAG, "fetchAllPlans SUBS error: ${subsResult.billingResult.toLogString()}")
            }
        }

        return plans
    }

    suspend fun acknowledgePurchase(purchase: Purchase): BillingResult {
        Log.i(TAG, "Acknowledging purchase")

        val billingResult = client.acknowledgePurchase(acknowledgePurchaseQueryParams(purchase.purchaseToken))
        if (billingResult.responseCode != BillingClient.BillingResponseCode.OK) {
            Log.e(TAG, "Error acknowledging purchase. ${billingResult.toLogString()}")
        } else {
            Log.i(TAG, "Purchase acknowledged")
        }

        return billingResult
    }

    private suspend fun fetchInAppProductDetailsCompat(): Pair<BillingResult, InAppProduct?>? =
        when (val code = client.isFeatureSupported(BillingClient.FeatureType.PRODUCT_DETAILS).responseCode) {
            BillingClient.BillingResponseCode.OK -> {
                val result = client.queryProductDetails(
                    productDetailsQueryParams(listOf(inAppProductId), BillingClient.ProductType.INAPP)
                )
                result.billingResult to result.productDetailsList?.findProduct(inAppProductId)
            }
            BillingClient.BillingResponseCode.FEATURE_NOT_SUPPORTED -> {
                Log.d(TAG, "Product Details feature not supported")
                null
            }
            else -> {
                Log.w(TAG, "Error checking product details feature: $code")
                null
            }
        }
}

private fun billingFlowQueryParams(product: ProductDetails, offerToken: String?): BillingFlowParams {
    val detailsParamsBuilder = BillingFlowParams.ProductDetailsParams.newBuilder()
        .setProductDetails(product)
    if (!offerToken.isNullOrEmpty()) {
        detailsParamsBuilder.setOfferToken(offerToken)
    }
    return BillingFlowParams.newBuilder()
        .setProductDetailsParamsList(listOf(detailsParamsBuilder.build()))
        .build()
}

private fun productDetailsQueryParams(productIds: List<String>, productType: String) =
    QueryProductDetailsParams.newBuilder()
        .setProductList(
            productIds.map { id ->
                QueryProductDetailsParams.Product.newBuilder()
                    .setProductId(id)
                    .setProductType(productType)
                    .build()
            }
        )
        .build()

private fun purchasesQueryParams(productType: String) =
    QueryPurchasesParams.newBuilder()
        .setProductType(productType)
        .build()

private fun acknowledgePurchaseQueryParams(purchaseToken: String) =
    AcknowledgePurchaseParams.newBuilder()
        .setPurchaseToken(purchaseToken)
        .build()

private fun List<Purchase>.findMatchingPurchase(productIds: Set<String>): Purchase? {
    val matching = filter { purchase -> purchase.products.any { it in productIds } }
    return matching.firstOrNull { it.purchaseState == Purchase.PurchaseState.PURCHASED }
        ?: matching.firstOrNull()
}

private fun List<ProductDetails>.findProduct(productId: String): InAppProduct? =
    find { it.productId == productId }?.toInAppProduct()

private fun ProductDetails.toLifetimePlan(): SubscriptionPlan? {
    val offer = oneTimePurchaseOfferDetails ?: return null
    return SubscriptionPlan(
        productId = productId,
        planType = PlanType.LIFETIME,
        title = title,
        description = description,
        formattedPrice = offer.formattedPrice,
        billingPeriod = null,
        hasFreeTrial = false,
        trialLabel = null,
        offerToken = null,
        productDetails = this,
        isSubscription = false,
        priceAmountMicros = offer.priceAmountMicros,
        priceCurrencyCode = offer.priceCurrencyCode,
    )
}

private fun ProductDetails.toSubscriptionPlan(): SubscriptionPlan? {
    val offers = subscriptionOfferDetails ?: return null
    if (offers.isEmpty()) return null

    val planType = when (productId) {
        AppConfig.PRODUCT_SUB_YEARLY -> PlanType.YEARLY
        AppConfig.PRODUCT_SUB_MONTHLY -> PlanType.MONTHLY
        AppConfig.PRODUCT_SUB_WEEKLY -> PlanType.WEEKLY
        else -> return null
    }

    val trialOffer = offers.firstOrNull { it.offerId == AppConfig.OFFER_FREE_TRIAL }
        ?: offers.firstOrNull { offer ->
            offer.pricingPhases.pricingPhaseList.any { it.priceAmountMicros == 0L }
        }
    val selectedOffer = trialOffer ?: offers.first()
    val phases = selectedOffer.pricingPhases.pricingPhaseList
    val freePhase = phases.firstOrNull { it.priceAmountMicros == 0L }
    val paidPhase = phases.lastOrNull { it.priceAmountMicros > 0L } ?: phases.lastOrNull() ?: return null

    return SubscriptionPlan(
        productId = productId,
        planType = planType,
        title = title,
        description = description,
        formattedPrice = paidPhase.formattedPrice,
        billingPeriod = paidPhase.billingPeriod,
        hasFreeTrial = freePhase != null,
        trialLabel = freePhase?.billingPeriod,
        offerToken = selectedOffer.offerToken,
        productDetails = this,
        isSubscription = true,
        priceAmountMicros = paidPhase.priceAmountMicros,
        priceCurrencyCode = paidPhase.priceCurrencyCode,
    )
}

private const val TAG = "BillingClientProxy"
