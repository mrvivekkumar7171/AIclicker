package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyAppStatus
import com.thesoftmax.aiclicker.core.common.permissions.domain.model.PermissionTaskerRunTasks
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

import android.content.Intent as AndroidIntent

/** Tells what prevents a third party app from being used, with the button to fix it. Nothing when it is ready. */
@Composable
internal fun ThirdPartyStatusBanner(
    status: ThirdPartyAppStatus,
    appName: String,
    onFixClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val title: String
    val description: String
    val buttonText: String
    when (status) {
        ThirdPartyAppStatus.Ready -> return

        is ThirdPartyAppStatus.NotInstalled -> {
            title = stringResource(R.string.third_party_status_not_installed_title, appName)
            description = stringResource(R.string.third_party_status_not_installed_desc)
            buttonText = stringResource(R.string.third_party_status_not_installed_button)
        }

        is ThirdPartyAppStatus.MissingPermission -> {
            title = stringResource(R.string.third_party_status_permission_title)
            description = stringResource(R.string.third_party_status_permission_desc, appName)
            buttonText = stringResource(R.string.third_party_status_permission_button)
        }

        is ThirdPartyAppStatus.ExternalAccessDisabled -> {
            title = stringResource(R.string.third_party_status_external_access_title, appName)
            description = stringResource(R.string.third_party_status_external_access_desc, appName)
            buttonText = stringResource(R.string.third_party_status_external_access_button, appName)
        }
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = AiClickerTheme.colors.warningContainer,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Row(
            modifier = Modifier.padding(
                start = AiClickerTheme.spacing.l,
                end = AiClickerTheme.spacing.m,
                top = AiClickerTheme.spacing.l,
                bottom = AiClickerTheme.spacing.s,
            ),
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_warning),
                contentDescription = null,
                tint = AiClickerTheme.colors.warning,
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs),
            ) {
                Text(text = title, style = MaterialTheme.typography.titleSmall)
                Text(text = description, style = MaterialTheme.typography.bodyMedium)
                Button(
                    onClick = onFixClicked,
                    modifier = Modifier.align(Alignment.End),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AiClickerTheme.colors.warning,
                        contentColor = AiClickerTheme.colors.warningContainer,
                    ),
                ) {
                    Text(text = buttonText)
                }
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun ThirdPartyStatusBannerPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                listOf(
                    ThirdPartyAppStatus.NotInstalled("com.example.app"),
                    ThirdPartyAppStatus.MissingPermission(PermissionTaskerRunTasks()),
                    ThirdPartyAppStatus.ExternalAccessDisabled(AndroidIntent()),
                    ThirdPartyAppStatus.Ready,
                ).forEach { status ->
                    ThirdPartyStatusBanner(status = status, appName = "Tasker", onFixClicked = {})
                }
            }
        }
    }
}
