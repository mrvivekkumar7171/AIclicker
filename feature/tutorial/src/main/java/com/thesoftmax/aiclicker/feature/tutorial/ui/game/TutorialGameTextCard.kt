package com.thesoftmax.aiclicker.feature.tutorial.ui.game

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign

import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.KlickrTheme
import com.thesoftmax.aiclicker.feature.tutorial.R

/** Card displaying an information of a tutorial game: its instructions, score, timer... */
@Composable
internal fun TutorialGameTextCard(
    text: String,
    modifier: Modifier = Modifier,
    textModifier: Modifier = Modifier,
) {
    ContentCard(modifier = modifier.fillMaxWidth()) {
        Text(
            text = text,
            modifier = textModifier.fillMaxWidth().padding(vertical = KlickrTheme.spacing.s),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
        )
    }
}

@ComponentPreviews
@Composable
private fun TutorialGameTextCardPreview() {
    KlickrTheme(dynamicColor = false) {
        Surface {
            TutorialGameTextCard(text = stringResource(R.string.message_score, 12))
        }
    }
}
