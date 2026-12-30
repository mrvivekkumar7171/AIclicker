package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.fromHtml

import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.ActionIconButton
import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.CardStyle
import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/**
 * The AI Clicker action to set in a third party app.
 *
 * @param stepsHtml how to set the action in the app. The action is set in the last step.
 * @param onOpenAppClicked called when the user wants to open the app, null if it can't be.
 */
@Composable
internal fun AiClickerActionCard(
    stepsHtml: List<String>,
    action: String,
    appName: String,
    onCopyClicked: () -> Unit,
    onOpenAppClicked: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    ContentCard(modifier = modifier.fillMaxWidth(), style = CardStyle.Outlined) {
        Column(verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s)) {
            stepsHtml.forEachIndexed { index, stepHtml -> AiClickerActionStep(index + 1, stepHtml) }
        }

        Row(
            modifier = Modifier.padding(top = AiClickerTheme.spacing.s),
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = action,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = FontFamily.Monospace,
            )
            ActionIconButton(
                icon = R.drawable.ds_ic_copy,
                contentDescription = stringResource(R.string.content_desc_third_party_copy_action),
                onClick = onCopyClicked,
            )
        }

        if (onOpenAppClicked != null) {
            OutlinedButton(
                onClick = onOpenAppClicked,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = AiClickerTheme.spacing.s),
            ) {
                Text(text = stringResource(R.string.third_party_open_app_button, appName))
            }
        }
    }
}

@Composable
private fun AiClickerActionStep(number: Int, stepHtml: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s)) {
        Text(
            text = "$number.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = remember(stepHtml) { AnnotatedString.fromHtml(stepHtml) },
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@ComponentPreviews
@Composable
private fun AiClickerActionCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            AiClickerActionCard(
                stepsHtml = listOf(
                    stringResource(R.string.third_party_macrodroid_reception_step_1),
                    stringResource(R.string.third_party_macrodroid_reception_step_2),
                    stringResource(R.string.third_party_macrodroid_reception_step_3),
                ),
                action = "com.thesoftmax.aiclicker.event.door_open",
                appName = stringResource(R.string.third_party_macrodroid_name),
                onCopyClicked = {},
                onOpenAppClicked = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
