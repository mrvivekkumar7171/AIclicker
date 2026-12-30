package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.item

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionVisualization

/**
 * The detection values of a screen condition: should it be detected, its detection type and threshold. They all share
 * the width of the row equally.
 */
@Composable
internal fun ScreenConditionValues(
    item: ScreenConditionUiItem,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        ScreenConditionValue { ScreenConditionIcon(item.shouldBeDetectedIcon) }
        item.detectionTypeIcon?.let { icon -> ScreenConditionValue { ScreenConditionIcon(icon) } }
        ScreenConditionValue {
            Text(
                text = item.thresholdText,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun RowScope.ScreenConditionValue(content: @Composable () -> Unit) {
    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
        content()
    }
}

@Composable
private fun ScreenConditionIcon(icon: Int) {
    Icon(
        painter = painterResource(icon),
        contentDescription = null,
        modifier = Modifier.size(ScreenConditionIconSize),
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

private val ScreenConditionIconSize = 16.dp

@ComponentPreviews
@Composable
private fun ScreenConditionValuesPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ScreenConditionValues(
                item = previewScreenConditionItem(
                    name = "Reward button",
                    visualization = ScreenConditionVisualization.Image(previewImageCondition()),
                    detectionTypeIcon = R.drawable.ic_detect_exact,
                    isInError = false,
                ),
                modifier = Modifier
                    .width(120.dp)
                    .padding(AiClickerTheme.spacing.s),
            )
        }
    }
}
