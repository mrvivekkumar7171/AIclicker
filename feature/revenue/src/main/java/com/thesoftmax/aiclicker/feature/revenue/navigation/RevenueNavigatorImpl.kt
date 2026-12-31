package com.thesoftmax.aiclicker.feature.revenue.navigation

import android.content.Context
import android.content.Intent
import com.thesoftmax.aiclicker.core.common.navigation.navigator.RevenueNavigator
import com.thesoftmax.aiclicker.feature.revenue.ui.BillingActivity
import com.thesoftmax.aiclicker.feature.revenue.ui.BillingSheet
import javax.inject.Inject

internal class RevenueNavigatorImpl @Inject constructor() : RevenueNavigator {

    override fun startPaywallActivity(context: Context) {
        val launchIntent = context.packageManager.getLaunchIntentForPackage(context.packageName) ?: return
        launchIntent.putExtra(RevenueNavigator.EXTRA_OPEN_SUBSCRIPTION, true)
        launchIntent.addFlags(
            Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_SINGLE_TOP or
                Intent.FLAG_ACTIVITY_CLEAR_TOP
        )
        context.startActivity(launchIntent)
    }

    override fun startPurchaseActivity(context: Context) {
        context.startActivity(BillingActivity.getStartIntent(context, BillingSheet.PURCHASE))
    }
}
