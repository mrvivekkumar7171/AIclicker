package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.expression.connector.composable

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.KlickrTheme
import com.thesoftmax.aiclicker.core.domain.model.AND
import com.thesoftmax.aiclicker.core.domain.model.OR
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.expression.conditionOperatorText
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.expression.connector.connectorColors

/**
 * The AND | OR segmented selector, colored as the connector pills.
 *
 * @param orItemModifier applied to the OR segment.
 */
@Composable
internal fun OperatorSelector(
    operator: Int,
    onOperatorChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
    orItemModifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(
            modifier = Modifier
                .clip(SegmentShape)
                .border(BorderStroke(ControlBorderWidth, MaterialTheme.colorScheme.onSurface), SegmentShape)
                .padding(ControlBorderWidth),
        ) {
            listOf(AND, OR).forEach { segmentOperator ->
                val isSelected = operator == segmentOperator
                val colors = connectorColors(segmentOperator)
                Box(
                    modifier = (if (segmentOperator == OR) orItemModifier else Modifier)
                        .size(width = 72.dp, height = 48.dp)
                        .background(if (isSelected) colors.pill else Color.Transparent)
                        .clickable(role = Role.RadioButton) { onOperatorChanged(segmentOperator) }
                        .semantics { selected = isSelected },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = conditionOperatorText(segmentOperator),
                        color = if (isSelected) colors.text else MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        letterSpacing = 0.04.em,
                    )
                }
            }
        }

        ControlLabel(stringResource(R.string.field_operator_title))
    }
}

private val ControlBorderWidth = 2.dp
private val SegmentShape = RoundedCornerShape(14.dp)

@ComponentPreviews
@Composable
private fun OperatorSelectorPreview() {
    KlickrTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                listOf(AND, OR).forEach { initialOperator ->
                    var operator by remember { mutableIntStateOf(initialOperator) }
                    OperatorSelector(operator = operator, onOperatorChanged = { operator = it })
                }
            }
        }
    }
}
