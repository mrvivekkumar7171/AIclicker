package com.thesoftmax.aiclicker.feature.revenue.navigation

import android.content.Context
import com.thesoftmax.aiclicker.core.common.navigation.navigator.RevenueNavigator
import com.thesoftmax.aiclicker.feature.revenue.ui.BillingActivity
import com.thesoftmax.aiclicker.feature.revenue.ui.BillingSheet
import javax.inject.Inject

internal class RevenueNavigatorImpl @Inject constructor(): RevenueNavigator {

    override fun startPaywallActivity(context: Context) {
        context.startActivity(BillingActivity.getStartIntent(context, BillingSheet.PAYWALL))
    }

    override fun startPurchaseActivity(context: Context) {
        context.startActivity(BillingActivity.getStartIntent(context, BillingSheet.PURCHASE))
    }
}