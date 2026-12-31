package com.thesoftmax.aiclicker.core.common.revenue.data.billing

import android.app.Activity
import android.content.Context
import com.android.billingclient.api.Purchase
import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.revenue.BuildConfig
import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk.BillingClientProxy
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk.BillingServiceConnection
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk.BillingUiFlowState
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk.InAppProduct
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk.PurchasesQueryResult
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.RestorePurchaseResult
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.SubscriptionPlan
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class BillingDataSource @Inject constructor(
    @ApplicationContext context: Context,
    @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
    billingServiceConnection: BillingServiceConnection,
    private val productDetailsManager: ProductDetailsManager,
    private val purchaseManager: NewPurchaseManager,
) {

    private val coroutineScopeIo: CoroutineScope =
        CoroutineScope(SupervisorJob() + ioDispatcher)

    private var billingClient: BillingClientProxy? = null
    private var alreadyOwnedRefreshJob: Job? = null

    private val _plans = MutableStateFlow<List<SubscriptionPlan>>(emptyList())
    val plans: StateFlow<List<SubscriptionPlan>> = _plans.asStateFlow()

    private val debugProduct: MutableStateFlow<InAppProduct?> =
        MutableStateFlow(null)
    val product: Flow<InAppProduct?> = combine(productDetailsManager.productDetails, debugProduct) { details, debugDetails ->
        debugDetails ?: details
    }

    private val debugBillingState: MutableStateFlow<DebugBillingState?> =
        MutableStateFlow(null)
    val purchaseState: Flow<InAppPurchaseState> = combine(purchaseManager.state, debugBillingState) { state, debugState ->
        debugState?.state ?: state
    }
    val purchaseDetails: Flow<PurchaseDetails> =
        combine(purchaseManager.details, debugBillingState) { details, debugState ->
            debugState?.applyTo(details) ?: details
        }

    private var debugReceiver: DebugBillingStateReceiver? = null

    init {
        coroutineScopeIo.launch { purchaseManager.restoreCachedPurchase() }

        billingServiceConnection.connect(
            productId = AppConfig.PRODUCT_LIFETIME,
            subscriptionProductIds = AppConfig.ALL_SUBSCRIPTION_PRODUCT_IDS,
            onClientAvailable = ::onBillingClientAvailable,
            onNewPurchasesListener = ::onPurchaseUpdatedFromBillingUiFlow,
            onAlreadyOwnedListener = ::onAlreadyOwnedFromBillingUiFlow,
        )

        if (BuildConfig.DEBUG) {
            debugReceiver = DebugBillingStateReceiver { billingState ->
                debugBillingState.value = billingState
                debugProduct.value =
                    if (billingState == null) null
                    else InAppProduct.Debug()
            }.apply { register(context) }
        }
    }

    private fun onBillingClientAvailable(client: BillingClientProxy) {
        billingClient = client

        coroutineScopeIo.launch {
            productDetailsManager.startMonitoring(client::fetchInAppProductDetails)
        }
        coroutineScopeIo.launch {
            _plans.value = client.fetchAllPlans()
        }
        coroutineScopeIo.launch {
            purchaseManager.refreshPurchasesUntilSettled(client::fetchInAppPurchases, client::acknowledgePurchase)
        }
    }

    private fun onPurchaseUpdatedFromBillingUiFlow(purchase: Purchase?) {
        val client = billingClient ?: return

        coroutineScopeIo.launch {
            purchaseManager.handleUiFlowPurchase(purchase, client::acknowledgePurchase)
        }
    }

    private fun onAlreadyOwnedFromBillingUiFlow() {
        val client = billingClient ?: return

        alreadyOwnedRefreshJob?.cancel()
        alreadyOwnedRefreshJob = coroutineScopeIo.launch {
            purchaseManager.refreshPurchasesUntilFound(client::fetchInAppPurchases, client::acknowledgePurchase)
        }
    }

    fun refreshPurchases(): Job? {
        val client = billingClient ?: return null

        return coroutineScopeIo.launch {
            purchaseManager.handlePurchasesQueryResult(client.fetchInAppPurchases(), client::acknowledgePurchase)
        }
    }

    suspend fun checkPurchases(): Boolean {
        val client = billingClient ?: return false

        return coroutineScopeIo.async {
            val result = client.fetchInAppPurchases()
            purchaseManager.handlePurchasesQueryResult(result, client::acknowledgePurchase)
            result is PurchasesQueryResult.Success
        }.await()
    }

    suspend fun restorePurchases(): RestorePurchaseResult {
        val client = billingClient ?: return RestorePurchaseResult.Unavailable

        return coroutineScopeIo.async {
            val result = client.fetchInAppPurchases()
            purchaseManager.handlePurchasesQueryResult(result, client::acknowledgePurchase)
            when (result) {
                is PurchasesQueryResult.Success -> {
                    if (result.purchase != null && result.purchase.purchaseState == Purchase.PurchaseState.PURCHASED) {
                        RestorePurchaseResult.Restored
                    } else {
                        RestorePurchaseResult.NoPurchasesFound
                    }
                }
                is PurchasesQueryResult.Failure -> RestorePurchaseResult.Unavailable
            }
        }.await()
    }

    suspend fun refreshUnsettledPurchases() {
        if (purchaseManager.isStateSettled.value) return
        refreshPurchases()?.join()
    }

    fun launchBillingFlow(activity: Activity): StateFlow<BillingUiFlowState>? {
        val client = billingClient ?: return null
        val details = productDetailsManager.productDetails.value ?: return null

        return client.launchBillingFlow(activity, details)
    }

    fun launchPlanPurchase(activity: Activity, productId: String): Boolean {
        val client = billingClient ?: return false
        val plan = _plans.value.firstOrNull { it.productId == productId }
        if (plan != null) {
            client.launchPlanBillingFlow(activity, plan)
            return true
        }
        if (productId == AppConfig.PRODUCT_LIFETIME) {
            return launchBillingFlow(activity) != null
        }
        return false
    }
}
