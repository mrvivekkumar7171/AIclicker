package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.item

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/**
 * The "first detected condition" choice, for a position on whichever screen condition is detected first. Laid out
 * like a [ScreenConditionWideCard].
 */
@Composable
internal fun FirstDetectedConditionCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WideConditionCard(
        onClick = onClick,
        modifier = modifier,
        thumbnail = {
            Icon(
                painter = painterResource(R.drawable.ic_screen_event),
                contentDescription = null,
                modifier = Modifier.size(IconSize),
            )
        },
    ) {
        WideConditionCardTitle(title = stringResource(R.string.item_condition_target_first_detected))
        if (LocalShowDescriptions.current) {
            WideConditionCardDescription(
                description = stringResource(R.string.item_condition_target_first_detected_desc),
                maxLines = 2,
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

private val IconSize = 40.dp

@ComponentPreviews
@Composable
private fun FirstDetectedConditionCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        FirstDetectedConditionCard(onClick = {}, modifier = Modifier.padding(AiClickerTheme.spacing.l))
    }
}
