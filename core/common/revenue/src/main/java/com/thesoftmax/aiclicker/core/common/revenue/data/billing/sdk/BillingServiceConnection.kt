package com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk

import android.content.Context
import android.util.Log
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.Purchase
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.issue.BillingIssue
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.issue.BillingIssueReporter
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.atomic.AtomicBoolean
import javax.inject.Inject

internal class BillingServiceConnection @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val issueReporter: BillingIssueReporter,
) {

    private var clientProxy: BillingClientProxy? = null
    private val isClientAvailableNotified = AtomicBoolean(false)

    fun connect(
        productId: String,
        subscriptionProductIds: List<String> = emptyList(),
        onClientAvailable: (BillingClientProxy) -> Unit,
        onNewPurchasesListener: (Purchase?) -> Unit,
        onAlreadyOwnedListener: () -> Unit,
    ) {
        if (clientProxy != null) return

        val proxy = BillingClientProxy(
            context = context,
            inAppProductId = productId,
            subscriptionProductIds = subscriptionProductIds,
            onPurchaseStateFromUiFlow = onNewPurchasesListener,
            onAlreadyOwnedFromUiFlow = onAlreadyOwnedListener,
        )
        clientProxy = proxy

        try {
            proxy.client.startConnection(object : BillingClientStateListener {
                override fun onBillingServiceDisconnected(): Unit = onDisconnected()
                override fun onBillingSetupFinished(p0: BillingResult): Unit = onSetupResult(p0, proxy, onClientAvailable)
            })
        } catch (isex: IllegalStateException) {
            Log.e(TAG, "Can't start billing service connection", isex)
            issueReporter.report(BillingIssue.CONNECTION_START_FAILED, debugMessage = isex.message)
            notifyClientAvailable(proxy, onClientAvailable)
        }
    }

    private fun onSetupResult(
        billingResult: BillingResult,
        proxy: BillingClientProxy,
        onClientAvailable: (BillingClientProxy) -> Unit,
    ) {
        val responseCode = billingResult.responseCode
        val debugMessage = billingResult.debugMessage

        Log.d(TAG, "onBillingSetupFinished: $responseCode $debugMessage")

        if (responseCode != BillingClient.BillingResponseCode.OK) {
            issueReporter.report(BillingIssue.SETUP_FAILED, responseCode, debugMessage)
        }

        notifyClientAvailable(proxy, onClientAvailable)
    }

    private fun notifyClientAvailable(proxy: BillingClientProxy, onClientAvailable: (BillingClientProxy) -> Unit) {
        if (!isClientAvailableNotified.compareAndSet(false, true)) return
        onClientAvailable(proxy)
    }

    private fun onDisconnected() {
        Log.i(TAG, "onBillingServiceDisconnected, will reconnect on next billing call")
    }
}

private const val TAG = "BillingServiceConnection"
