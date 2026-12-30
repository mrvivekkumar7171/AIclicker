package com.thesoftmax.aiclicker.feature.launcher.ui.settings.pro

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.dropUnlessResumed

import com.thesoftmax.aiclicker.core.common.navigation.navigator.getRevenueNavigator
import com.thesoftmax.aiclicker.core.ui.composable.pro.ProHelpDialog
import com.thesoftmax.aiclicker.core.ui.composable.pro.openPlayStoreOrderHistory

/** The Pro field of the settings, wired to the purchase screens, Google Play and the help dialog. */
@Composable
internal fun ProSettingsField(
    state: ProFieldUiState,
    onCheckAgain: () -> Unit,
    getPurchaseInfo: () -> String?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    var showHelp by rememberSaveable { mutableStateOf(false) }

    val onBuy = dropUnlessResumed { context.getRevenueNavigator().startPurchaseActivity(context) }
    val onManage = dropUnlessResumed { context.openPlayStoreOrderHistory() }
    val actions = remember(context, onBuy, onManage, onCheckAgain, getPurchaseInfo) {
        ProFieldActions(
            onBuy = onBuy,
            onCheckAgain = onCheckAgain,
            onShowHelp = { showHelp = true },
            onManage = onManage,
            onCopyInfo = { context.copyPurchaseInfo(getPurchaseInfo()) },
        )
    }

    ProStatusField(state = state, actions = actions, modifier = modifier)

    if (showHelp) {
        ProHelpDialog(onDismiss = { showHelp = false })
    }
}
