package com.thesoftmax.aiclicker.feature.revenue.ui.paywall

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.LoadableButton
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig
import com.thesoftmax.aiclicker.feature.revenue.R

@Composable
internal fun PaywallScreen(
    onDismiss: () -> Unit,
    viewModel: PaywallViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current
    val context = LocalContext.current
    val currentOnDismiss by rememberUpdatedState(onDismiss)

    LaunchedEffect(Unit) {
        viewModel.loadAdIfNeeded(context)
    }

    LaunchedEffect(uiState is PaywallUiState.CreditEarned) {
        if (uiState is PaywallUiState.CreditEarned) {
            viewModel.loadAdIfNeeded(context)
        }
    }

    LaunchedEffect(uiState) {
        when (uiState) {
            PaywallUiState.Finished -> currentOnDismiss()
            is PaywallUiState.Ready -> activity?.let(viewModel::onAdReadyForAutoShow)
            else -> Unit
        }
    }

    PaywallSheet(
        uiState = uiState,
        onWatchAdClicked = { activity?.let(viewModel::showAd) },
        onRetryClicked = { viewModel.retryAd(context) },
        onCloseClicked = currentOnDismiss,
    )
}

@Composable
internal fun PaywallSheet(
    uiState: PaywallUiState,
    onWatchAdClicked: () -> Unit,
    onRetryClicked: () -> Unit,
    onCloseClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = SHEET_MIN_HEIGHT)
            .padding(AiClickerTheme.spacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m, Alignment.CenterVertically),
    ) {
        Text(
            text = stringResource(R.string.rewarded_ad_title),
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
        )

        when (uiState) {
            PaywallUiState.Loading -> {
                Text(
                    text = stringResource(R.string.rewarded_ad_loading),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
                CircularProgressIndicator()
                OutlinedButton(
                    onClick = onCloseClicked,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(text = stringResource(R.string.rewarded_ad_close_button))
                }
            }

            is PaywallUiState.Ready -> {
                Text(
                    text = stringResource(R.string.rewarded_ad_ready),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
                LoadableButton(
                    text = stringResource(R.string.rewarded_ad_watch_button),
                    onClick = onWatchAdClicked,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedButton(
                    onClick = onCloseClicked,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(text = stringResource(R.string.rewarded_ad_close_button))
                }
            }

            is PaywallUiState.Cooldown -> {
                Text(
                    text = stringResource(R.string.rewarded_ad_cooldown_message, uiState.remainingSeconds),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
                OutlinedButton(
                    onClick = onCloseClicked,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(text = stringResource(R.string.rewarded_ad_close_button))
                }
            }

            is PaywallUiState.LimitReached -> {
                Text(
                    text = stringResource(
                        R.string.rewarded_ad_limit_reached,
                        uiState.adsWatchedIn12h,
                        uiState.maxAdsPer12h,
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
                OutlinedButton(
                    onClick = onCloseClicked,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(text = stringResource(R.string.rewarded_ad_close_button))
                }
            }

            is PaywallUiState.CreditEarned -> {
                Text(
                    text = stringResource(
                        R.string.rewarded_ad_credit_earned,
                        uiState.creditsEarned,
                        uiState.creditsRequired,
                    ),
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                )
                val nextButtonText = when {
                    uiState.limitReached -> stringResource(R.string.subscription_watch_ad_limit_reached)
                    uiState.cooldownSeconds > 0 -> stringResource(
                        R.string.subscription_watch_ad_cooldown,
                        uiState.cooldownSeconds,
                    )
                    else -> stringResource(R.string.rewarded_ad_watch_next_button)
                }
                LoadableButton(
                    text = nextButtonText,
                    onClick = onWatchAdClicked,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !uiState.limitReached && uiState.cooldownSeconds == 0,
                )
                OutlinedButton(
                    onClick = onCloseClicked,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(text = stringResource(R.string.rewarded_ad_close_button))
                }
            }

            is PaywallUiState.Error -> {
                Text(
                    text = stringResource(R.string.rewarded_ad_error_message),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
                LoadableButton(
                    text = stringResource(R.string.rewarded_ad_retry_button),
                    onClick = onRetryClicked,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedButton(
                    onClick = onCloseClicked,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(text = stringResource(R.string.rewarded_ad_close_button))
                }
            }

            PaywallUiState.AdFreeActivated -> {
                Text(
                    text = stringResource(R.string.rewarded_ad_free_activated),
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                )
                CircularProgressIndicator()
            }

            PaywallUiState.Finished -> Unit
        }
    }
}

private val SHEET_MIN_HEIGHT = 220.dp
