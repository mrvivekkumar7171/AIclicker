package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme

/** The alias of a condition in its expression, displayed on the top end corner of its card. */
@Composable
internal fun ConditionAliasBadge(alias: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .sizeIn(minWidth = BadgeMinSize, minHeight = BadgeMinSize)
            .background(MaterialTheme.colorScheme.primary, BadgeShape)
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = alias,
            color = MaterialTheme.colorScheme.onPrimary,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
        )
    }
}

/**
 * @return the alias of the condition at [index] in its expression: A to Z, then A1 to Z1, A2 to Z2...
 */
internal fun conditionAlias(index: Int): String {
    val letter = 'A' + index % ALPHABET_SIZE
    val round = index / ALPHABET_SIZE
    return if (round == 0) letter.toString() else "$letter$round"
}

private const val ALPHABET_SIZE = 26
private val BadgeMinSize = 18.dp
private val BadgeShape = RoundedCornerShape(9.dp)

@ComponentPreviews
@Composable
private fun ConditionAliasBadgePreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                listOf(0, 1, 25, 26, 53).forEach { index -> ConditionAliasBadge(alias = conditionAlias(index)) }
            }
        }
    }
}
