package com.thesoftmax.aiclicker.feature.tutorial.ui

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.KlickrTheme
import com.thesoftmax.aiclicker.feature.tutorial.R

/** Icon and name of the displayed tutorial category or slideshow, in a bordered card. */
@Composable
internal fun TutorialHeaderCard(
    @StringRes titleRes: Int,
    @DrawableRes iconRes: Int,
    modifier: Modifier = Modifier,
) {
    ContentCard(
        modifier = modifier.fillMaxWidth(),
        border = BorderStroke(HEADER_BORDER_WIDTH, colorResource(R.color.tutorial_header_card_border)),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(KlickrTheme.spacing.l),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(HEADER_ICON_SIZE),
            )

            Text(
                text = stringResource(titleRes),
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.headlineSmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@ComponentPreviews
@Composable
private fun TutorialHeaderCardPreview() {
    KlickrTheme(dynamicColor = false) {
        Surface {
            TutorialHeaderCard(
                titleRes = R.string.tutorial_category_root_name,
                iconRes = R.drawable.ic_tutorial_slideshow,
                modifier = Modifier.padding(KlickrTheme.spacing.l),
            )
        }
    }
}

/** Same as the View based header. */
private val HEADER_ICON_SIZE = 64.dp
private val HEADER_BORDER_WIDTH = 2.dp
