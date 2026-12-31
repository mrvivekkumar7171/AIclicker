package com.thesoftmax.aiclicker.core.common.navigation.navigator

import android.content.Context
import com.thesoftmax.aiclicker.core.common.navigation.NavigationEntryPoint
import dagger.hilt.EntryPoints

interface RevenueNavigator {
    fun startPaywallActivity(context: Context)
    fun startPurchaseActivity(context: Context)

    companion object {
        const val EXTRA_OPEN_SUBSCRIPTION = "extra_open_subscription"
    }
}

fun Context.getRevenueNavigator(): RevenueNavigator =
    EntryPoints
        .get(applicationContext, NavigationEntryPoint::class.java)
        .revenueNavigator()
