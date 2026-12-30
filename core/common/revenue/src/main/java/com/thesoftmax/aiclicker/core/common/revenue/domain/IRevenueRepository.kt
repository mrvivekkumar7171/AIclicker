package com.thesoftmax.aiclicker.core.common.revenue.domain

import android.app.Activity
import android.content.Context
import com.thesoftmax.aiclicker.core.base.Dumpable
import com.thesoftmax.aiclicker.core.base.addDumpTabulationLvl
import com.thesoftmax.aiclicker.core.base.dumpWithTimeout
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.AdState
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProDiagnostics
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProModeInfo
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PurchaseState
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

    val paywallFinished: SharedFlow<Unit>

    fun startUserConsentRequestUiFlowIfNeeded(activity: Activity)
    fun startPrivacySettingUiFlow(activity: Activity)


    fun startPlayStoreBillingUiFlow(activity: Activity)
    fun notifyPaywallFinished()

    fun refreshPurchases()
    /**
     * Google Play can be unreachable for a while after the process start, leaving a pro user with a non purchased
     * state. Call this before showing the paywall to ask Play again, waiting for a short time for its answer.
     */
    suspend fun refreshUnsettledPurchases()
    /**
     * Asks Google Play for the purchases once, waiting a few seconds for its answer, and updates [proStatus].
     * Returns true if Google Play answered.
     */
    suspend fun checkPurchasesAgain(): Boolean
    /** Current Pro diagnostics for troubleshooting, or null if unavailable. */
    fun getProDiagnostics(): ProDiagnostics?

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