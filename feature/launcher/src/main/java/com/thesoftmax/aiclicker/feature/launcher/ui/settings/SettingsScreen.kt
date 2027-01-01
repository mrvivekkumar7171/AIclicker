package com.thesoftmax.aiclicker.feature.launcher.ui.settings

import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed

import com.thesoftmax.aiclicker.core.base.data.getOpenWebBrowserIntent
import com.thesoftmax.aiclicker.core.common.designsystem.components.appbar.AppTopBar
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.DataDisplayField
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.SelectorField
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.SwitchField
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ScreenPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.launcher.R

@Composable
fun SettingsScreen(
    onNavigateUp: () -> Unit,
    onSubscriptionClick: () -> Unit,
    onPermissionsClick: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current as? ComponentActivity

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { viewModel.refreshPermissions() }

    Settings(
        uiState = uiState,
        onNavigateUp = dropUnlessResumed(block = onNavigateUp),
        onSubscriptionClick = dropUnlessResumed(block = onSubscriptionClick),
        onSwitchClick = viewModel::toggle,
        onPermissionsClick = dropUnlessResumed(block = onPermissionsClick),
        onPrivacySettingsClick = dropUnlessResumed { activity?.let(viewModel::showPrivacySettings) },
        onTroubleshootingClick = dropUnlessResumed { activity?.let(viewModel::showTroubleshootingDialog) },
        onOpenSourceLicensesClick = dropUnlessResumed {
            activity?.let { runCatching { it.startActivity(getOpenWebBrowserIntent(OPEN_SOURCE_LICENSES_URL.toUri())) } }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun Settings(
    uiState: SettingsUiState?,
    onNavigateUp: () -> Unit,
    onSubscriptionClick: () -> Unit,
    onSwitchClick: (SettingsSwitch) -> Unit,
    onPermissionsClick: () -> Unit,
    onPrivacySettingsClick: () -> Unit,
    onTroubleshootingClick: () -> Unit,
    onOpenSourceLicensesClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        modifier = modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            AppTopBar(
                title = stringResource(R.string.activity_settings_title),
                onNavigateUp = onNavigateUp,
                scrollBehavior = scrollBehavior,
            )
        },
    ) { contentPadding ->
        if (uiState == null) return@Scaffold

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
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                SettingsGroupCard(title = stringResource(R.string.list_header_settings_subscription)) {
                    SettingsCardRow {
                        SelectorField(
                            title = stringResource(R.string.field_subscription_title),
                            onClick = onSubscriptionClick,
                        )
                    }
                }

                SettingsGroupCard(title = stringResource(R.string.list_header_settings_permissions)) {
                    SettingsCardRow {
                        SelectorField(
                            title = stringResource(R.string.field_permissions_state_title),
                            onClick = onPermissionsClick,
                        )
                    }
                    SettingsSwitches(
                        switches = uiState.switches.filter { it.type.section == SettingsSection.PERMISSIONS },
                        onSwitchClick = onSwitchClick,
                        showFirstDivider = true,
                    )
                }

                SettingsGroupCard(title = stringResource(R.string.list_header_settings_ui)) {
                    SettingsSwitches(
                        switches = uiState.switches.filter { it.type.section == SettingsSection.UI },
                        onSwitchClick = onSwitchClick,
                    )
                }

                SettingsGroupCard(title = stringResource(R.string.list_header_settings_app)) {
                    SettingsCardRow {
                        SelectorField(
                            title = stringResource(R.string.field_troubleshooting),
                            onClick = onTroubleshootingClick,
                        )
                    }
                    if (uiState.showPrivacySettings) {
                        GroupDivider()
                        SettingsCardRow {
                            SelectorField(
                                title = stringResource(R.string.field_privacy),
                                onClick = onPrivacySettingsClick,
                            )
                        }
                    }
                    GroupDivider()
                    SettingsCardRow {
                        DataDisplayField(
                            title = stringResource(R.string.field_app_version),
                            description = FieldDescription.Single(uiState.appVersion),
                        )
                    }
                    GroupDivider()
                    SettingsCardRow {
                        SelectorField(
                            title = stringResource(R.string.field_open_source_licenses),
                            onClick = onOpenSourceLicensesClick,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsGroupCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 4.dp, bottom = 8.dp),
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                content = content,
            )
        }
    }
}

@Composable
private fun SettingsCardRow(
    content: @Composable () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 2.dp),
    ) {
        content()
    }
}

@Composable
private fun GroupDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f),
    )
}

@Composable
private fun SettingsSwitches(
    switches: List<SettingsUiState.Switch>,
    onSwitchClick: (SettingsSwitch) -> Unit,
    showFirstDivider: Boolean = false,
) {
    switches.forEachIndexed { index, switch ->
        if (index != 0 || showFirstDivider) GroupDivider()
        SettingsCardRow {
            SwitchField(
                title = stringResource(switch.type.title),
                description = FieldDescription.Single(stringResource(switch.type.description)),
                checked = switch.checked,
                onCheckedChange = { onSwitchClick(switch.type) },
            )
        }
    }
}

private const val OPEN_SOURCE_LICENSES_URL = "https://github.com/mrvivekkumar7171/AIclicker"
private val ContentMaxWidth = 800.dp

@ScreenPreviews
@Composable
private fun SettingsPreview() {
    AiClickerTheme(dynamicColor = false) {
        Settings(
            uiState = SettingsUiState(
                switches = SettingsSwitch.entries.mapIndexed { index, type ->
                    SettingsUiState.Switch(type = type, checked = index % 2 == 0)
                },
                showPrivacySettings = true,
                pro = null,
                missingPermissionsCount = 1,
                appVersion = "4.1.2 - PlayStore - com.thesoftmax.aiclicker",
            ),
            onNavigateUp = {},
            onSubscriptionClick = {},
            onSwitchClick = {},
            onPermissionsClick = {},
            onPrivacySettingsClick = {},
            onTroubleshootingClick = {},
            onOpenSourceLicensesClick = {},
        )
    }
}
