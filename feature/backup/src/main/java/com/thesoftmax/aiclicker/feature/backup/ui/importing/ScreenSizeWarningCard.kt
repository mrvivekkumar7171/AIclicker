package com.thesoftmax.aiclicker.feature.backup.ui.importing

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.backup.R

/** Explains the "Different screen size" labels of the imported scenarios: `[warning icon] text`. */
@Composable
internal fun ScreenSizeWarningCard(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = AiClickerTheme.colors.warningContainer,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = AiClickerTheme.spacing.m),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                painter = painterResource(R.drawable.backup_ic_warning),
                contentDescription = null,
                modifier = Modifier.size(WarningIconSize),
                tint = AiClickerTheme.colors.warning,
            )
            Text(
                text = stringResource(R.string.backup_screen_size_warning),
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

private val WarningIconSize = 20.dp

@ComponentPreviews
@Composable
private fun ScreenSizeWarningCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ScreenSizeWarningCard(modifier = Modifier.padding(AiClickerTheme.spacing.l))
        }
    }
}
