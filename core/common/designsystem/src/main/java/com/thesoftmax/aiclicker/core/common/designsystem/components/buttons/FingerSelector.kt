package com.thesoftmax.aiclicker.core.common.designsystem.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/**
 * Selector for the fingers of a gesture, with a trailing button to add a finger until [MAX_FINGER_COUNT] is reached.
 *
 * @param fingersInError indexes of the fingers to display in error when they are not selected.
 */
@Composable
fun FingerSelector(
    fingerCount: Int,
    selectedIndex: Int,
    onFingerClick: (index: Int) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier,
    fingersInError: Set<Int> = emptySet(),
    addContentDescription: String? = null,
) {
    require(fingerCount in 1..MAX_FINGER_COUNT) { "Finger count must be in 1..$MAX_FINGER_COUNT" }

    val canAddFinger = fingerCount < MAX_FINGER_COUNT
    val buttonCount = if (canAddFinger) fingerCount + 1 else fingerCount

    AiClickerSegmentedButtonRow(modifier = modifier.fillMaxWidth()) {
        repeat(fingerCount) { index ->
            AiClickerSegmentedButton(
                selected = index == selectedIndex,
                onClick = { onFingerClick(index) },
                shape = SegmentedButtonDefaults.itemShape(index, buttonCount),
                colors = aiClickerSegmentedButtonColors(isError = index in fingersInError),
                label = { SegmentedButtonLabel(SegmentedButtonItem(text = "${index + 1}", icon = R.drawable.ds_ic_finger)) },
            )
        }

        if (canAddFinger) {
            AiClickerSegmentedButton(
                selected = false,
                onClick = onAddClick,
                shape = SegmentedButtonDefaults.itemShape(fingerCount, buttonCount),
                colors = aiClickerSegmentedButtonColors(),
                label = {
                    SegmentedButtonLabel(
                        SegmentedButtonItem(icon = R.drawable.ds_ic_add, contentDescription = addContentDescription)
                    )
                },
            )
        }
    }
}

const val MAX_FINGER_COUNT = 5

@ComponentPreviews
@Composable
private fun FingerSelectorPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
            ) {
                var fingerCount by remember { mutableIntStateOf(2) }
                var selectedIndex by remember { mutableIntStateOf(0) }
                FingerSelector(
                    fingerCount = fingerCount,
                    selectedIndex = selectedIndex,
                    onFingerClick = { selectedIndex = it },
                    onAddClick = { fingerCount++ },
                )

                FingerSelector(
                    fingerCount = 3,
                    selectedIndex = 0,
                    onFingerClick = {},
                    onAddClick = {},
                    fingersInError = setOf(0, 2),
                )

                FingerSelector(
                    fingerCount = MAX_FINGER_COUNT,
                    selectedIndex = 4,
                    onFingerClick = {},
                    onAddClick = {},
                )
            }
        }
    }
}
