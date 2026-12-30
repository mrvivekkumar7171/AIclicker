package com.thesoftmax.aiclicker.feature.backup.ui.common

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.backup.R

/** A small informative text with an icon: `[icon] text`. */
@Composable
internal fun BackupNote(
    @DrawableRes icon: Int,
    text: String,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m)) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(NoteIconSize),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

private val NoteIconSize = 20.dp

@ComponentPreviews
@Composable
private fun BackupNotePreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            BackupNote(
                icon = R.drawable.backup_ic_info,
                text = "Condition images are included, so smart scenarios can make large backups.",
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
