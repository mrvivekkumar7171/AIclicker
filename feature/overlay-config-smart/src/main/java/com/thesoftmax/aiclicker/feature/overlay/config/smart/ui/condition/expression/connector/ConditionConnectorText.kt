package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.expression.connector

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.domain.model.AND
import com.thesoftmax.aiclicker.core.domain.model.OR
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ConditionConnectorUiState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.expression.conditionOperatorText

/**
 * A connector of the conditions expression displayed as plain text in a conditions list, stacked like the pills of the
 * brief panel but without their colors. In the error color when the connector is in error.
 */
@Composable
internal fun ConditionConnectorText(
    connector: ConditionConnectorUiState,
    height: Dp,
    modifier: Modifier = Modifier,
) {
    val color =
        if (connector.isInError) MaterialTheme.colorScheme.error
        else MaterialTheme.colorScheme.onSurfaceVariant

    Column(
        modifier = modifier.height(height),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(1.dp, Alignment.CenterVertically),
    ) {
        when (connector) {
            is ConditionConnectorUiState.Start ->
                Text(text = parenthesesText('(', connector.openingParentheses), color = color, style = PillTextStyle)

            is ConditionConnectorUiState.End ->
                Text(text = parenthesesText(')', connector.closingParentheses), color = color, style = PillTextStyle)

            is ConditionConnectorUiState.Between -> {
                if (connector.closingParentheses > 0) Text(
                    text = parenthesesText(')', connector.closingParentheses),
                    color = color,
                    style = StackedParenthesesTextStyle,
                )
                Text(text = conditionOperatorText(connector.operator), color = color, style = PillTextStyle)
                if (connector.openingParentheses > 0) Text(
                    text = parenthesesText('(', connector.openingParentheses),
                    color = color,
                    style = StackedParenthesesTextStyle,
                )
            }
        }
    }
}

/** @return true if the connector has something to display: always between conditions, only parentheses at the edges. */
internal val ConditionConnectorUiState.hasText: Boolean
    get() = when (this) {
        is ConditionConnectorUiState.Start -> openingParentheses > 0
        is ConditionConnectorUiState.Between -> true
        is ConditionConnectorUiState.End -> closingParentheses > 0
    }

@ComponentPreviews
@Composable
private fun ConditionConnectorTextPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                listOf(
                    ConditionConnectorUiState.Start(openingParentheses = 2, isInError = false),
                    ConditionConnectorUiState.Between(0, 0, AND, 0, isInError = false),
                    ConditionConnectorUiState.Between(1, 2, OR, 1, isInError = false),
                    ConditionConnectorUiState.Between(2, 5, AND, 3, isInError = true),
                    ConditionConnectorUiState.End(closingParentheses = 1, isInError = false),
                ).forEach { connector ->
                    ConditionConnectorText(connector = connector, height = 100.dp)
                }
            }
        }
    }
}
