package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha

import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/** Common layout of the fields: `[leading] content [trailing]`, the content taking all remaining width. */
@Composable
internal fun FieldRow(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leading: (@Composable () -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AiClickerTheme.dimensions.fieldMinHeight)
            .alpha(if (enabled) ALPHA_ENABLED else ALPHA_DISABLED),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leading != null) {
            Box(
                modifier = Modifier.size(AiClickerTheme.dimensions.dialogChoiceIconSize),
                contentAlignment = Alignment.Center,
            ) {
                leading()
            }
        }

        Box(modifier = Modifier.weight(1f)) {
            content()
        }

        trailing?.invoke()
    }
}

private const val ALPHA_ENABLED = 1f
private const val ALPHA_DISABLED = 0.5f
