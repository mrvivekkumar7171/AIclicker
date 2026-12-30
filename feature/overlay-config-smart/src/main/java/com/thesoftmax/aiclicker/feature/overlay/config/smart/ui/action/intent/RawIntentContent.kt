package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.components.dropdown.DropdownField
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.TextInputWithButtonField
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.digits
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.domain.model.action.intent.IntentExtra
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** The content of the [IntentDialog] for a custom intent, configuring each of its fields. */
@Composable
internal fun RawIntentContent(
    uiState: IntentContentUiState.Raw,
    onSendingTypeSelected: (IntentSendingTypeDropdownItem) -> Unit,
    onIntentActionChanged: (String) -> Unit,
    onIntentActionSearchClicked: () -> Unit,
    onFlagsChanged: (String) -> Unit,
    onFlagsSearchClicked: () -> Unit,
    onComponentNameChanged: (String) -> Unit,
    onComponentNameSearchClicked: () -> Unit,
    onExtraClicked: (IntentExtra<out Any>) -> Unit,
    onAddExtraClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isActivity = !uiState.sendingType.isBroadcast

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
    ) {
        DropdownField(
            items = intentSendingTypeDropdownItems,
            selectedItem = uiState.sendingType,
            onItemSelected = onSendingTypeSelected,
            label = stringResource(R.string.dropdown_intent_sending_type_label),
        )

        TextInputWithButtonField(
            value = uiState.intentAction,
            onValueChange = onIntentActionChanged,
            label = stringResource(R.string.field_intent_action_label),
            buttonIcon = R.drawable.ds_ic_search,
            onButtonClick = onIntentActionSearchClicked,
            showButton = isActivity,
            isError = uiState.intentActionError,
            helperText =
                if (isActivity) null
                else stringResource(R.string.field_intent_action_broadcast_helper),
        )

        TextInputWithButtonField(
            value = uiState.flags,
            onValueChange = onFlagsChanged,
            label = stringResource(R.string.field_intent_flags_label),
            buttonIcon = R.drawable.ds_ic_search,
            onButtonClick = onFlagsSearchClicked,
            inputTransformation = InputTransformation.digits(),
        )

        TextInputWithButtonField(
            value = uiState.componentName,
            onValueChange = onComponentNameChanged,
            label = stringResource(
                if (isActivity) R.string.field_intent_component_name_label
                else R.string.field_intent_component_name_optional_label
            ),
            buttonIcon = R.drawable.ds_ic_search,
            onButtonClick = onComponentNameSearchClicked,
            showButton = isActivity,
            isError = uiState.componentNameError,
        )

        IntentExtrasCard(
            extras = uiState.extras,
            onExtraClicked = onExtraClicked,
            onAddExtraClicked = onAddExtraClicked,
        )
    }
}

@ComponentPreviews
@Composable
private fun RawIntentContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            RawIntentContent(
                uiState = IntentContentUiState.Raw(
                    sendingType = IntentSendingTypeDropdownItem(isBroadcast = true),
                    intentAction = "com.example.ACTION",
                    intentActionError = false,
                    flags = "335544320",
                    componentName = "",
                    componentNameError = false,
                    extras = listOf(previewIntentExtraItem),
                ),
                onSendingTypeSelected = {},
                onIntentActionChanged = {},
                onIntentActionSearchClicked = {},
                onFlagsChanged = {},
                onFlagsSearchClicked = {},
                onComponentNameChanged = {},
                onComponentNameSearchClicked = {},
                onExtraClicked = {},
                onAddExtraClicked = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
