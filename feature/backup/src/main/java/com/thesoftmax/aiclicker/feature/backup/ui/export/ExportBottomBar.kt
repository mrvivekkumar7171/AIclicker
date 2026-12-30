package com.thesoftmax.aiclicker.feature.backup.ui.export

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.components.text.countText
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.backup.R
import com.thesoftmax.aiclicker.feature.backup.ui.common.BackupButtonHeight
import com.thesoftmax.aiclicker.feature.backup.ui.common.fileSizeText

/**
 * Bottom bar of the export selection: `number of scenarios and estimated size [export]`.
 *
 * @param sizeEstimateBytes the estimated size of the backup, hidden when null.
 */
@Composable
internal fun ExportBottomBar(
    selectedCount: Int,
    sizeEstimateBytes: Long?,
    canExport: Boolean,
    onExportClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = BarCornerRadius, topEnd = BarCornerRadius),
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Row(
            modifier = Modifier
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(AiClickerTheme.spacing.l),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = countText(R.plurals.backup_scenario_count, selectedCount.toLong()),
                    style = MaterialTheme.typography.titleMedium,
                )
                if (sizeEstimateBytes != null) {
                    Text(
                        text = stringResource(R.string.backup_export_size_estimate, fileSizeText(sizeEstimateBytes)),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            Button(
                onClick = onExportClick,
                modifier = Modifier.heightIn(min = BackupButtonHeight),
                enabled = canExport,
                contentPadding = ButtonDefaults.ButtonWithIconContentPadding,
            ) {
                Icon(
                    painter = painterResource(R.drawable.backup_ic_upload),
                    contentDescription = null,
                    modifier = Modifier.size(ButtonDefaults.IconSize),
                )
                Text(
                    text = stringResource(R.string.backup_export_button),
                    modifier = Modifier.padding(start = ButtonDefaults.IconSpacing),
                )
            }
        }
    }
}

private val BarCornerRadius = 24.dp

@ComponentPreviews
@Composable
private fun ExportBottomBarPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l)) {
                ExportBottomBar(selectedCount = 3, sizeEstimateBytes = 14_000_000, canExport = true, onExportClick = {})
                ExportBottomBar(selectedCount = 0, sizeEstimateBytes = null, canExport = false, onExportClick = {})
            }
        }
    }
}
