package com.thesoftmax.aiclicker.feature.revenue.ui.subscription

import android.content.Context
import android.text.format.DateFormat
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.thesoftmax.aiclicker.core.base.extensions.safeStartWebBrowserActivity
import com.thesoftmax.aiclicker.core.common.designsystem.R as DsR
import com.thesoftmax.aiclicker.core.common.designsystem.components.appbar.AppTopBar
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.AdState
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PlanType
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.SubscriptionPlan
import com.thesoftmax.aiclicker.core.ui.R as UiR
import com.thesoftmax.aiclicker.feature.revenue.BuildConfig
import com.thesoftmax.aiclicker.feature.revenue.R
import java.text.NumberFormat
import java.util.Currency
import java.util.Date

@Composable
internal fun SubscriptionScreen(
    onNavigateUp: () -> Unit,
    viewModel: SubscriptionViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        viewModel.refresh()
        viewModel.loadAdIfNeeded(context)
    }

    LaunchedEffect(uiState.adsState, uiState.isAdLimitReached) {
        if (uiState.adsState == AdState.INITIALIZED && !uiState.isAdLimitReached) {
            viewModel.loadAdIfNeeded(context)
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            viewModel.onSubscriptionClosed()
        }
    }

    val feedbackMessage = uiState.feedback?.let { feedback ->
        stringResource(
            when (feedback) {
                SubscriptionFeedback.RESTORED -> R.string.subscription_restore_restored
                SubscriptionFeedback.NO_PURCHASES_FOUND -> R.string.subscription_restore_none
                SubscriptionFeedback.BILLING_UNAVAILABLE -> R.string.subscription_restore_unavailable
                SubscriptionFeedback.PURCHASE_UNAVAILABLE -> R.string.subscription_plan_purchase_unavailable
                SubscriptionFeedback.AD_LOAD_FAILED -> R.string.subscription_ad_failed
            }
        )
    }

    LaunchedEffect(uiState.feedback) {
        if (feedbackMessage != null) {
            snackbarHostState.showSnackbar(feedbackMessage)
            viewModel.clearFeedback()
        }
    }

    SubscriptionContent(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        onNavigateUp = onNavigateUp,
        onWatchRewardedAd = { activity?.let(viewModel::watchRewardedAd) },
        onUseCreditsForDay = viewModel::activateAdFreeDay,
        onSelectPlan = viewModel::selectPlan,
        onPurchasePlan = { productId -> activity?.let { viewModel.purchasePlan(it, productId) } },
        onRestorePurchases = viewModel::restorePurchases,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SubscriptionContent(
    uiState: SubscriptionUiState,
    snackbarHostState: SnackbarHostState,
    onNavigateUp: () -> Unit,
    onWatchRewardedAd: () -> Unit,
    onUseCreditsForDay: () -> Unit,
    onSelectPlan: (PlanType) -> Unit,
    onPurchasePlan: (String) -> Unit,
    onRestorePurchases: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    val context = LocalContext.current

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.subscription_screen_title),
                onNavigateUp = onNavigateUp,
                scrollBehavior = scrollBehavior,
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { contentPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(contentPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = ContentMaxWidth)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .navigationBarsPadding()
                    .padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                CreditsCard(
                    uiState = uiState,
                    formatTimestamp = { formatDateTime(context, it) },
                    onWatchRewardedAd = onWatchRewardedAd,
                    onUseCreditsForDay = onUseCreditsForDay,
                )

                PlansSection(
                    uiState = uiState,
                    onSelectPlan = onSelectPlan,
                    onPurchasePlan = onPurchasePlan,
                    onRestorePurchases = onRestorePurchases,
                )
            }
        }
    }
}

@Composable
private fun CreditsCard(
    uiState: SubscriptionUiState,
    formatTimestamp: (Long) -> String,
    onWatchRewardedAd: () -> Unit,
    onUseCreditsForDay: () -> Unit,
) {
    val status = uiState.creditStatus
    val requiredCredits = AppConfig.CREDITS_REQUIRED_FOR_DAY
    val remainingNeeded = (requiredCredits - status.availableCredits).coerceAtLeast(0)
    val creditLabel = stringResource(
        if (status.availableCredits == 1) R.string.subscription_credit_singular else R.string.subscription_credit_plural
    )
    var showCreditsInfoDialog by remember { mutableStateOf(false) }

    if (showCreditsInfoDialog) {
        AlertDialog(
            onDismissRequest = { showCreditsInfoDialog = false },
            title = {
                Text(text = stringResource(R.string.subscription_credits_info_title))
            },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(
                        text = stringResource(R.string.subscription_credits_info_body),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showCreditsInfoDialog = false }) {
                    Text(text = stringResource(R.string.subscription_credits_info_dismiss))
                }
            },
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(R.string.subscription_credits_section_title),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    modifier = Modifier.weight(1f),
                )

                IconButton(
                    onClick = { showCreditsInfoDialog = true },
                    modifier = Modifier.size(36.dp),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_info_outline),
                        contentDescription = stringResource(R.string.subscription_credits_info_button),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = status.availableCredits.toString(),
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = creditLabel,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(bottom = 5.dp),
                            )
                        }

                        when {
                            status.isAdFreeActive -> StatusPill(
                                text = stringResource(R.string.subscription_credits_status_active),
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                iconRes = DsR.drawable.ds_ic_confirm,
                            )
                            remainingNeeded == 0 -> StatusPill(
                                text = stringResource(R.string.subscription_credits_status_ready),
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            )
                            else -> StatusPill(
                                text = stringResource(R.string.subscription_credits_status_need_more, remainingNeeded),
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            )
                        }
                    }

                    if (!status.isAdFreeActive && status.availableCredits < requiredCredits) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            repeat(requiredCredits) { index ->
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(8.dp)
                                        .clip(RoundedCornerShape(50))
                                        .background(
                                            if (index < status.availableCredits) {
                                                MaterialTheme.colorScheme.primary
                                            } else {
                                                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
                                            }
                                        ),
                                )
                            }
                        }
                    }

                    if (status.isAdFreeActive && status.adFreeUntilMs > 0L) {
                        Text(
                            text = stringResource(
                                R.string.subscription_ad_free_until,
                                formatTimestamp(status.adFreeUntilMs),
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    } else {
                        Text(
                            text = stringResource(R.string.subscription_credits_hint_unlock),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            val showSpinner = uiState.isAdLoading && !uiState.isAdLimitReached && uiState.cooldownSecondsRemaining == 0
            val watchButtonText = when {
                uiState.isAdLimitReached -> stringResource(R.string.subscription_watch_ad_limit_reached)
                uiState.cooldownSecondsRemaining > 0 -> stringResource(
                    R.string.subscription_watch_ad_cooldown,
                    uiState.cooldownSecondsRemaining,
                )
                else -> stringResource(R.string.subscription_watch_ad_with_quota)
            }

            Button(
                onClick = onWatchRewardedAd,
                enabled = !uiState.isAdLimitReached && uiState.cooldownSecondsRemaining == 0,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp),
            ) {
                if (showSpinner) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                } else if (!uiState.isAdLimitReached && uiState.cooldownSecondsRemaining == 0) {
                    Icon(
                        painter = painterResource(UiR.drawable.ic_play_arrow),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(
                    text = watchButtonText,
                    textAlign = TextAlign.Center,
                )
            }

            if (!status.isAdFreeActive) {
                if (uiState.canUseCreditsForDay) {
                    FilledTonalButton(
                        onClick = onUseCreditsForDay,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.subscription_use_credits_button),
                            textAlign = TextAlign.Center,
                        )
                    }
                } else {
                    OutlinedButton(
                        onClick = onUseCreditsForDay,
                        enabled = false,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.subscription_use_credits_button),
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PlansSection(
    uiState: SubscriptionUiState,
    onSelectPlan: (PlanType) -> Unit,
    onPurchasePlan: (String) -> Unit,
    onRestorePurchases: () -> Unit,
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.subscription_plans_section_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            maxLines = 2,
        )

        if (uiState.isProUnlocked) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        painter = painterResource(DsR.drawable.ds_ic_confirm),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(20.dp),
                    )
                    Text(
                        text = stringResource(R.string.subscription_pro_unlocked),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                }
            }
        }

        val plansToShow = uiState.plans.ifEmpty { defaultFallbackPlans() }

        val selectedPlan = plansToShow.find { it.planType == uiState.selectedPlanType } ?: plansToShow.first()

        plansToShow.forEach { plan ->
            PlanCard(
                plan = plan,
                isSelected = plan.planType == selectedPlan.planType,
                isProUnlocked = uiState.isProUnlocked,
                onClick = { onSelectPlan(plan.planType) },
            )
            if (plan.planType == PlanType.LIFETIME && plansToShow.any { it.planType != PlanType.LIFETIME }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        color = MaterialTheme.colorScheme.outlineVariant,
                    )
                    Text(
                        text = stringResource(R.string.subscription_or_pay_monthly_divider),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        color = MaterialTheme.colorScheme.outlineVariant,
                    )
                }
            }
        }

        val disclaimerTextRes = if (selectedPlan.planType == PlanType.LIFETIME) {
            R.string.subscription_lifetime_disclaimer
        } else {
            R.string.subscription_trial_auto_renew_disclaimer
        }

        Text(
            text = stringResource(disclaimerTextRes),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
        )

        val ctaTextRes = when (selectedPlan.planType) {
            PlanType.YEARLY,
            PlanType.MONTHLY -> R.string.subscription_cta_start_7_day_trial
            PlanType.WEEKLY -> R.string.subscription_cta_start_3_day_trial
            PlanType.LIFETIME -> R.string.subscription_cta_unlock_lifetime
        }

        Button(
            onClick = { onPurchasePlan(selectedPlan.productId) },
            enabled = !uiState.isProUnlocked,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp),
        ) {
            Text(
                text = stringResource(ctaTextRes),
                textAlign = TextAlign.Center,
            )
        }

        OutlinedButton(
            onClick = onRestorePurchases,
            enabled = !uiState.isRestoringPurchases,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp),
        ) {
            if (uiState.isRestoringPurchases) {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    strokeWidth = 2.dp,
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = stringResource(R.string.subscription_restore_purchases),
                textAlign = TextAlign.Center,
            )
        }

        val termsUrl = BuildConfig.TERMS_OF_SERVICE_URL
        val privacyUrl = BuildConfig.PRIVACY_POLICY_URL
        if (termsUrl.isNotBlank() || privacyUrl.isNotBlank()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (termsUrl.isNotBlank()) {
                    TextButton(
                        onClick = { context.safeStartWebBrowserActivity(termsUrl) },
                    ) {
                        Text(
                            text = stringResource(R.string.subscription_terms_link),
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }
                if (privacyUrl.isNotBlank()) {
                    TextButton(
                        onClick = { context.safeStartWebBrowserActivity(privacyUrl) },
                    ) {
                        Text(
                            text = stringResource(R.string.subscription_privacy_link),
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PlanCard(
    plan: SubscriptionPlan,
    isSelected: Boolean,
    isProUnlocked: Boolean,
    onClick: () -> Unit,
) {
    val isYearly = plan.planType == PlanType.YEARLY
    val isPrimaryIcon = plan.planType == PlanType.YEARLY || plan.planType == PlanType.LIFETIME
    val isAvailable = plan.productDetails != null && plan.formattedPrice.isNotBlank()

    val iconRes = when (plan.planType) {
        PlanType.LIFETIME -> R.drawable.ic_plan_lifetime
        PlanType.YEARLY -> R.drawable.ic_plan_yearly
        PlanType.MONTHLY -> R.drawable.ic_plan_monthly
        PlanType.WEEKLY -> R.drawable.ic_plan_weekly
    }
    val title = when (plan.planType) {
        PlanType.LIFETIME -> stringResource(R.string.subscription_plan_lifetime)
        PlanType.YEARLY -> stringResource(R.string.subscription_plan_yearly)
        PlanType.MONTHLY -> stringResource(R.string.subscription_plan_monthly)
        PlanType.WEEKLY -> stringResource(R.string.subscription_plan_weekly)
    }
    val subtitle: String? = when (plan.planType) {
        PlanType.LIFETIME -> stringResource(R.string.subscription_plan_subtitle_lifetime)
        PlanType.WEEKLY,
        PlanType.MONTHLY,
        PlanType.YEARLY -> if (isAvailable) {
            formatPerWeekPrice(plan)?.let { formatted ->
                stringResource(R.string.subscription_plan_per_week_format, formatted)
            }
        } else {
            null
        }
    }

    Card(
        onClick = onClick,
        enabled = !isProUnlocked,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        border = if (isSelected) {
            BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
        } else {
            BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
        },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.22f)
            } else {
                MaterialTheme.colorScheme.surfaceContainerLow
            },
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(AiClickerTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    modifier = Modifier.size(42.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = if (isPrimaryIcon) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.secondaryContainer
                    },
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            painter = painterResource(iconRes),
                            contentDescription = null,
                            tint = if (isPrimaryIcon) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSecondaryContainer
                            },
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                    )
                    if (subtitle != null) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                if (isAvailable) {
                    val priceText = when (plan.planType) {
                        PlanType.LIFETIME -> stringResource(R.string.subscription_plan_price_lifetime, plan.formattedPrice)
                        PlanType.YEARLY -> stringResource(R.string.subscription_plan_price_yearly, plan.formattedPrice)
                        PlanType.MONTHLY -> stringResource(R.string.subscription_plan_price_monthly, plan.formattedPrice)
                        PlanType.WEEKLY -> stringResource(R.string.subscription_plan_price_weekly, plan.formattedPrice)
                    }
                    Text(
                        text = priceText,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                    )
                } else {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    ) {
                        Text(
                            text = stringResource(R.string.subscription_plan_unavailable_badge),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    }
                }
            }

            if (plan.planType == PlanType.LIFETIME || plan.hasFreeTrial || isYearly) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    if (plan.planType == PlanType.LIFETIME) {
                        InfoChip(
                            text = stringResource(R.string.subscription_plan_no_subscription),
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        )
                    } else if (plan.hasFreeTrial) {
                        val trialText = plan.trialLabel ?: stringResource(
                            if (plan.planType == PlanType.WEEKLY) {
                                R.string.subscription_plan_free_trial_weekly
                            } else {
                                R.string.subscription_plan_free_trial
                            }
                        )
                        InfoChip(
                            text = trialText,
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        )
                    }
                    if (isYearly) {
                        InfoChip(
                            text = stringResource(R.string.subscription_plan_best_value),
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusPill(
    text: String,
    containerColor: androidx.compose.ui.graphics.Color,
    contentColor: androidx.compose.ui.graphics.Color,
    iconRes: Int? = null,
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = containerColor,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (iconRes != null) {
                Icon(
                    painter = painterResource(iconRes),
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(14.dp),
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = contentColor,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun InfoChip(
    text: String,
    containerColor: androidx.compose.ui.graphics.Color,
    contentColor: androidx.compose.ui.graphics.Color,
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = containerColor,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        )
    }
}

private fun defaultFallbackPlans(): List<SubscriptionPlan> = listOf(
    SubscriptionPlan(
        productId = AppConfig.PRODUCT_LIFETIME,
        planType = PlanType.LIFETIME,
        title = "Lifetime",
        description = "",
        formattedPrice = AppConfig.FALLBACK_PRICE_LIFETIME,
        billingPeriod = null,
        hasFreeTrial = false,
        trialLabel = null,
        offerToken = null,
        productDetails = null,
        isSubscription = false,
    ),
    SubscriptionPlan(
        productId = AppConfig.PRODUCT_SUB_YEARLY,
        planType = PlanType.YEARLY,
        title = "Yearly",
        description = "",
        formattedPrice = AppConfig.FALLBACK_PRICE_YEARLY,
        billingPeriod = "P1Y",
        hasFreeTrial = true,
        trialLabel = null,
        offerToken = null,
        productDetails = null,
        isSubscription = true,
    ),
    SubscriptionPlan(
        productId = AppConfig.PRODUCT_SUB_MONTHLY,
        planType = PlanType.MONTHLY,
        title = "Monthly",
        description = "",
        formattedPrice = AppConfig.FALLBACK_PRICE_MONTHLY,
        billingPeriod = "P1M",
        hasFreeTrial = true,
        trialLabel = null,
        offerToken = null,
        productDetails = null,
        isSubscription = true,
    ),
    SubscriptionPlan(
        productId = AppConfig.PRODUCT_SUB_WEEKLY,
        planType = PlanType.WEEKLY,
        title = "Weekly",
        description = "",
        formattedPrice = AppConfig.FALLBACK_PRICE_WEEKLY,
        billingPeriod = "P1W",
        hasFreeTrial = true,
        trialLabel = "3-day free trial",
        offerToken = null,
        productDetails = null,
        isSubscription = true,
    ),
)

private fun formatPerWeekPrice(plan: SubscriptionPlan): String? {
    val micros = plan.priceAmountMicros ?: return null
    val currencyCode = plan.priceCurrencyCode?.takeIf { it.isNotBlank() } ?: return null
    val divisor = when (plan.planType) {
        PlanType.WEEKLY -> 1.0
        PlanType.MONTHLY -> 4.333
        PlanType.YEARLY -> 52.0
        PlanType.LIFETIME -> return null
    }
    return runCatching {
        val formatter = NumberFormat.getCurrencyInstance()
        formatter.currency = Currency.getInstance(currencyCode)
        formatter.format((micros / 1_000_000.0) / divisor)
    }.getOrNull()
}

private fun formatDateTime(context: Context, timestampMs: Long): String {
    val date = Date(timestampMs)
    val dateText = DateFormat.getMediumDateFormat(context).format(date)
    val timeText = DateFormat.getTimeFormat(context).format(date)
    return "$dateText, $timeText"
}

private val ContentMaxWidth = 800.dp
