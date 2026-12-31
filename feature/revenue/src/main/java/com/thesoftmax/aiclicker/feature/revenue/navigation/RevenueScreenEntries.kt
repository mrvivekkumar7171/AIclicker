package com.thesoftmax.aiclicker.feature.revenue.navigation

import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.thesoftmax.aiclicker.core.common.navigation.ScreenEntries
import com.thesoftmax.aiclicker.core.common.navigation.SubscriptionRoute
import com.thesoftmax.aiclicker.feature.revenue.ui.subscription.SubscriptionScreen
import javax.inject.Inject

internal class RevenueScreenEntries @Inject constructor() : ScreenEntries {

    override fun NavGraphBuilder.register(navController: NavController) {
        composable<SubscriptionRoute> {
            SubscriptionScreen(
                onNavigateUp = dropUnlessResumed { navController.popBackStack<SubscriptionRoute>(inclusive = true) },
            )
        }
    }
}
