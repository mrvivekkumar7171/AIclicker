package com.thesoftmax.aiclicker.feature.backup.ui.importing

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.backup.R

/** A short note under a scenario name: `[icon] text`, both in [color]. */
@Composable
internal fun ScenarioRowNote(
    @DrawableRes icon: Int,
    text: String,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs),
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(NoteIconSize),
            tint = color,
        )
        Text(text = text, style = MaterialTheme.typography.labelMedium, color = color)
    }
}

/** "⚠ Different screen size", under the name of a scenario created on a device with another screen size. */
@Composable
internal fun ScreenSizeMismatchLabel(modifier: Modifier = Modifier) {
    ScenarioRowNote(
        icon = R.drawable.backup_ic_warning,
        text = stringResource(R.string.backup_screen_size_mismatch),
        color = AiClickerTheme.colors.warning,
        modifier = modifier,
    )
}

private val NoteIconSize = 14.dp

@ComponentPreviews
@Composable
private fun ScenarioRowNotePreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                ScreenSizeMismatchLabel()
                ScenarioRowNote(
                    icon = R.drawable.backup_ic_error,
                    text = stringResource(R.string.backup_import_newer_version),
                    color = MaterialTheme.colorScheme.error,
                )
            }
        }
    }
}
