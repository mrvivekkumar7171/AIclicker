package com.thesoftmax.aiclicker.core.common.revenue.domain

import android.app.Activity
import android.content.Context
import com.thesoftmax.aiclicker.core.base.Dumpable
import com.thesoftmax.aiclicker.core.base.addDumpTabulationLvl
import com.thesoftmax.aiclicker.core.base.dumpWithTimeout
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.AdState
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProDiagnostics
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProModeInfo
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PurchaseState
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.RestorePurchaseResult
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.SubscriptionPlan
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.UserBillingState
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.UserConsentState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.PrintWriter
import kotlin.time.Duration

interface IRevenueRepository : Dumpable {

    val userConsentState: Flow<UserConsentState>
    val isPrivacySettingRequired: Flow<Boolean>

    val userBillingState: StateFlow<UserBillingState>

    val proModeInfo: Flow<ProModeInfo?>
    val adsState: StateFlow<AdState>
    val purchaseState: StateFlow<PurchaseState>
    val proStatus: StateFlow<ProStatus>
    val trialAvailable: Flow<Boolean>

    val creditStatus: StateFlow<CreditStatus>
    val subscriptionPlans: StateFlow<List<SubscriptionPlan>>

    val paywallFinished: SharedFlow<Unit>

    fun startUserConsentRequestUiFlowIfNeeded(activity: Activity)
    fun startPrivacySettingUiFlow(activity: Activity)

    fun startPlayStoreBillingUiFlow(activity: Activity)
    fun startPlanPurchaseFlow(activity: Activity, productId: String): Boolean
    suspend fun restorePurchases(): RestorePurchaseResult
    fun notifyPaywallFinished()

    fun refreshPurchases()
    suspend fun refreshUnsettledPurchases()
    suspend fun checkPurchasesAgain(): Boolean
    fun getProDiagnostics(): ProDiagnostics?

    fun refreshCreditStatus()
    fun canWatchRewardedAd(): Boolean
    fun activateAdFreeDay(): Boolean
    fun tryAutoActivateAdFreeForPlayback(): Boolean

    fun loadAdIfNeeded(context: Context)
    fun showAd(activity: Activity)
    fun requestTrial()
    fun consumeTrial(): Duration?

    override fun dump(writer: PrintWriter, prefix: CharSequence) {
        val contentPrefix = prefix.addDumpTabulationLvl()

        writer.apply {
            append(prefix).println("* RevenueRepository:")
            append(contentPrefix)
                .append("- userBillingState=${userBillingState.dumpWithTimeout()}; ")
                .append("isPrivacySettingRequired=${isPrivacySettingRequired.dumpWithTimeout()}; ")
                .println()
        }
    }
}
