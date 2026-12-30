package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.ui.composable.pro.ProHelpDialog
import com.thesoftmax.aiclicker.core.ui.R as UiR
import com.thesoftmax.aiclicker.feature.launcher.R
import com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model.ProGraceReminderUiState

import java.text.DateFormat
import java.util.Date

/** Warns that Google Play can't find the Pro purchase, and that Pro will end at the end of the grace period. */
@Composable
internal fun ProGraceBanner(
    reminder: ProGraceReminderUiState,
    onSettingsClick: () -> Unit,
    onDismissClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dateFormat = remember { DateFormat.getDateInstance(DateFormat.MEDIUM) }
    val graceEndDate = dateFormat.format(Date(reminder.graceEndMs))
    val buttonColors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.onErrorContainer)
    var showHelp by rememberSaveable { mutableStateOf(false) }

    Card(
        modifier = modifier.padding(bottom = AiClickerTheme.spacing.s),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer,
            contentColor = MaterialTheme.colorScheme.onErrorContainer,
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = AiClickerTheme.spacing.l, end = AiClickerTheme.spacing.s, top = AiClickerTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs),
        ) {
            Text(
                text = stringResource(R.string.field_pro_grace_period_title),
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = stringResource(R.string.field_pro_grace_period_desc, graceEndDate),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(end = AiClickerTheme.spacing.s),
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs, Alignment.End),
            ) {
                TextButton(onClick = onDismissClick, colors = buttonColors) {
                    Text(stringResource(R.string.button_pro_grace_dismiss))
                }
                TextButton(onClick = onSettingsClick, colors = buttonColors) {
                    Text(stringResource(R.string.button_pro_grace_settings))
                }
                TextButton(onClick = { showHelp = true }, colors = buttonColors) {
                    Text(stringResource(UiR.string.button_pro_help))
                }
            }
        }
    }

    if (showHelp) {
        ProHelpDialog(onDismiss = { showHelp = false })
    }
}

@ComponentPreviews
@Composable
private fun ProGraceBannerPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ProGraceBanner(
                reminder = ProGraceReminderUiState(graceEndMs = 1_760_000_000_000),
                onSettingsClick = {},
                onDismissClick = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
