package com.thesoftmax.aiclicker.core.common.designsystem.components.lists

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.KlickrTheme


/** Title of a section of a list, underlined by a divider. */
@Composable
fun ListHeader(
    title: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = KlickrTheme.spacing.l, end = KlickrTheme.spacing.l, top = KlickrTheme.spacing.s),
    ) {
        Text(
            text = title,
            modifier = Modifier
                .padding(KlickrTheme.spacing.m)
                .semantics { heading() },
            style = KlickrTheme.typography.listItemTitle,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        HorizontalDivider(modifier = Modifier.padding(bottom = KlickrTheme.spacing.s))
    }
}

@ComponentPreviews
@Composable
private fun ListHeaderPreview() {
    KlickrTheme(dynamicColor = false) {
        Surface {
            Column {
                ListHeader(title = "Header title")
                ListHeader(title = "Header with a very long title that doesn't fit on a single line")
            }
        }
    }
}
