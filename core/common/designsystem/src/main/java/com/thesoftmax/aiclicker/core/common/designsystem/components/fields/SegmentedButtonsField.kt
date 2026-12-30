package com.thesoftmax.aiclicker.core.common.designsystem.components.fields

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.SegmentedButtonItem
import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.SegmentedButtons
import com.thesoftmax.aiclicker.core.common.designsystem.components.dividers.HorizontalFieldDivider
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.TitleAndDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/**
 * Field with [SegmentedButtons] at its end. Replaces both the dual state text and the multi state fields.
 *
 * @param itemModifier modifier applied to each button, to track the position of a button for example.
 */
@Composable
fun SegmentedButtonsField(
    title: String,
    items: List<SegmentedButtonItem>,
    selectedIndex: Int?,
    onSelectionChange: (Int?) -> Unit,
    modifier: Modifier = Modifier,
    description: FieldDescription? = null,
    selectionRequired: Boolean = true,
    enabled: Boolean = true,
    itemModifier: (index: Int) -> Modifier = { Modifier },
) {
    FieldRow(
        modifier = modifier,
        trailing = {
            SegmentedButtons(
                items = items,
                selectedIndex = selectedIndex,
                onSelectionChange = onSelectionChange,
                modifier = Modifier.padding(vertical = AiClickerTheme.spacing.s),
                selectionRequired = selectionRequired,
                enabled = enabled,
                itemModifier = itemModifier,
            )
        },
    ) {
        TitleAndDescription(title = title, description = description)
    }
}

@ComponentPreviews
@Composable
private fun SegmentedButtonsFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                val operatorDescriptions = listOf(
                    "All conditions must be fulfilled",
                    "Only one condition must be fulfilled, the first one found stops the detection",
                )
                var operator by remember { mutableStateOf<Int?>(1) }
                SegmentedButtonsField(
                    title = "Text buttons",
                    items = listOf(SegmentedButtonItem(text = "AND"), SegmentedButtonItem(text = "OR")),
                    selectedIndex = operator,
                    onSelectionChange = { operator = it },
                    description = FieldDescription.Stable(operatorDescriptions, operator ?: 0),
                )

                HorizontalFieldDivider()

                var iconSelection by remember { mutableStateOf<Int?>(null) }
                SegmentedButtonsField(
                    title = "Icon buttons",
                    items = listOf(
                        SegmentedButtonItem(icon = R.drawable.ds_ic_add),
                        SegmentedButtonItem(icon = R.drawable.ds_ic_finger),
                        SegmentedButtonItem(icon = R.drawable.ds_ic_chevron_right),
                    ),
                    selectedIndex = iconSelection,
                    onSelectionChange = { iconSelection = it },
                    description = FieldDescription.Single("Selection not required"),
                    selectionRequired = false,
                )
            }
        }
    }
}
