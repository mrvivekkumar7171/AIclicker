package com.thesoftmax.aiclicker.feature.tutorial.ui.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.KlickrTheme
import com.thesoftmax.aiclicker.feature.tutorial.R
import com.thesoftmax.aiclicker.feature.tutorial.domain.model.TutorialCategoryUiItems
import com.thesoftmax.aiclicker.feature.tutorial.ui.TutorialHeaderCard

/** Name, icon and long description of the displayed category, on top of its content. */
@Composable
internal fun TutorialCategoryHeader(
    header: TutorialCategoryUiItems.Header,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(KlickrTheme.spacing.xl),
    ) {
        TutorialHeaderCard(
            titleRes = header.categoryNameRes,
            iconRes = header.iconRes,
        )

        Text(
            text = stringResource(header.descriptionRes),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = KlickrTheme.spacing.l),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
        )
    }
}

@ComponentPreviews
@Composable
private fun TutorialCategoryHeaderPreview() {
    KlickrTheme(dynamicColor = false) {
        Surface {
            TutorialCategoryHeader(
                header = TutorialCategoryUiItems.Header(
                    categoryNameRes = R.string.tutorial_category_root_name,
                    descriptionRes = R.string.tutorial_category_root_desc_long,
                    iconRes = R.drawable.ic_tutorials,
                ),
                modifier = Modifier.padding(KlickrTheme.spacing.l),
            )
        }
    }
}
