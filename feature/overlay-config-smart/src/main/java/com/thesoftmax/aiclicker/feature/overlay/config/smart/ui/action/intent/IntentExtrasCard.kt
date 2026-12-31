package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.intent

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.TitleIconButton
import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.components.dividers.HorizontalFieldDivider
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.SelectorField
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions
import com.thesoftmax.aiclicker.core.domain.model.action.intent.IntentExtra
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** @param description what the extras become once sent, null if they are kept as they are. */
@Composable
internal fun IntentExtrasCard(
    extras: List<IntentExtraItem>,
    onExtraClicked: (IntentExtra<out Any>) -> Unit,
    onAddExtraClicked: () -> Unit,
    modifier: Modifier = Modifier,
    description: String? = null,
) {
    ContentCard(
        modifier = modifier.fillMaxWidth(),
        title = stringResource(R.string.field_intent_extra_title),
        titleAction = {
            TitleIconButton(
                icon = R.drawable.ds_ic_add,
                contentDescription = stringResource(R.string.content_desc_add_button),
                onClick = onAddExtraClicked,
            )
        },
    ) {
        if (description != null && LocalShowDescriptions.current) ExtrasText(description)
        if (extras.isEmpty()) ExtrasText(stringResource(R.string.field_intent_extras_desc_empty))

        extras.forEachIndexed { index, item ->
            if (index != 0) HorizontalFieldDivider()

            SelectorField(
                title = item.key,
                onClick = { onExtraClicked(item.extra) },
                description = FieldDescription.Single(
                    if (item.nameInApp == null) item.value
                    else stringResource(R.string.field_intent_extra_desc_with_name, item.nameInApp, item.value)
                ),
                alwaysShowDescription = true,
            )
        }
    }
}

@Composable
private fun ExtrasText(text: String) {
    Text(
        text = text,
        style = AiClickerTheme.typography.fieldDescription,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@ComponentPreviews
@Composable
private fun IntentExtrasCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            IntentExtrasCard(
                extras = listOf(previewIntentExtraItem.copy(nameInApp = "%extra_text")),
                onExtraClicked = {},
                onAddExtraClicked = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                description = "Sent as task variables",
            )
        }
    }
}

internal val previewIntentExtraItem = IntentExtraItem(
    extra = IntentExtra(id = Identifier(id = 1L), actionId = Identifier(id = 2L), key = "EXTRA_TEXT", value = "Hello"),
    key = "EXTRA_TEXT",
    value = "Hello",
    nameInApp = null,
)
