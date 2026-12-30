package com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme

/**
 * Field selecting the time unit of a duration.
 *
 * @param units the units visible to the user, from the smallest to the largest. Use the same list with
 *              [findAppropriateTimeUnit] to select a unit the user can see.
 */
@Composable
fun TimeUnitDropdownField(
    selectedUnit: TimeUnitDropdownItem,
    onUnitSelected: (TimeUnitDropdownItem) -> Unit,
    modifier: Modifier = Modifier,
    units: List<TimeUnitDropdownItem> = timeUnitDropdownItems,
    label: String = stringResource(R.string.ds_dropdown_label_time_unit),
    enabled: Boolean = true,
) {
    DropdownField(
        items = units,
        selectedItem = selectedUnit,
        onItemSelected = onUnitSelected,
        modifier = modifier,
        label = label,
        enabled = enabled,
    )
}

@ComponentPreviews
@Composable
private fun TimeUnitDropdownFieldPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                var allUnitsSelection by remember { mutableStateOf<TimeUnitDropdownItem>(TimeUnitDropdownItem.Hours) }
                TimeUnitDropdownField(
                    selectedUnit = allUnitsSelection,
                    onUnitSelected = { allUnitsSelection = it },
                )

                var restrictedSelection by remember { mutableStateOf<TimeUnitDropdownItem>(TimeUnitDropdownItem.Seconds) }
                TimeUnitDropdownField(
                    selectedUnit = restrictedSelection,
                    onUnitSelected = { restrictedSelection = it },
                    units = listOf(TimeUnitDropdownItem.Seconds, TimeUnitDropdownItem.Minutes),
                    label = "Seconds and minutes only",
                )
            }
        }
    }
}
