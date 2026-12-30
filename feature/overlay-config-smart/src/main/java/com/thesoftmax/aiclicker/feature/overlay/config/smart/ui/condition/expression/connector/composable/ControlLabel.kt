package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.expression.connector.composable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

@Composable
internal fun ControlLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@ComponentPreviews
@Composable
private fun ControlLabelPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Box(modifier = Modifier.padding(16.dp)) {
                ControlLabel(text = stringResource(R.string.field_operator_title))
            }
        }
    }
}
