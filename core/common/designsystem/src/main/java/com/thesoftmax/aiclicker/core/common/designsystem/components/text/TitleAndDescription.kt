package com.thesoftmax.aiclicker.core.common.designsystem.components.text

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.TextStyle

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.components.badges.ErrorBadge
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions


@Composable
fun TitleAndDescription(
    title: String,
    modifier: Modifier = Modifier,
    description: FieldDescription? = null,
    isError: Boolean = false,
    titleIcon: Painter? = null,
    alwaysShowDescription: Boolean = false,
) {
    val titleStyle = AiClickerTheme.typography.fieldTitle

    Column(modifier = modifier) {
        Row(
            modifier = Modifier.padding(vertical = AiClickerTheme.spacing.xxs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (isError) {
                ErrorBadge()
                Spacer(Modifier.width(AiClickerTheme.spacing.s))
            }

            // Sized on the title line height, as a compound drawable would be.
            if (titleIcon != null) {
                Icon(
                    painter = titleIcon,
                    contentDescription = null,
                    modifier = Modifier.size(with(LocalDensity.current) { titleStyle.lineHeight.toDp() }),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(Modifier.width(AiClickerTheme.spacing.s))
            }

            Text(
                text = title,
                style = titleStyle,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }

        if (description != null && (alwaysShowDescription || isError || LocalShowDescriptions.current)) {
            Description(
                description = description,
                modifier = Modifier.padding(vertical = AiClickerTheme.spacing.xxs),
                style = AiClickerTheme.typography.fieldDescription,
                color = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun Description(description: FieldDescription, modifier: Modifier, style: TextStyle, color: Color) {
    when (description) {
        is FieldDescription.Single ->
            Text(text = description.text, modifier = modifier, style = style, color = color)

        // All descriptions are laid out on top of each other so the Box takes the height of the tallest one.
        is FieldDescription.Stable -> Box(modifier = modifier) {
            description.texts.forEachIndexed { index, text ->
                Text(
                    text = text,
                    modifier =
                        if (index == description.selectedIndex) Modifier.fillMaxWidth()
                        else Modifier.fillMaxWidth().alpha(0f).clearAndSetSemantics {},
                    style = style,
                    color = color,
                )
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun TitleAndDescriptionPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
            ) {
                TitleAndDescription(title = "Title only")

                TitleAndDescription(
                    title = "Title and description",
                    description = FieldDescription.Single("Simple description"),
                )

                TitleAndDescription(
                    title = "Stable description",
                    description = FieldDescription.Stable(
                        texts = listOf(
                            "Short description",
                            "A much longer description, wrapping on several lines and reserving the height.",
                        ),
                        selectedIndex = 0,
                    ),
                )

                TitleAndDescription(
                    title = "Title icon",
                    description = FieldDescription.Single("Simple description"),
                    titleIcon = painterResource(R.drawable.ds_ic_chevron_right),
                )

                TitleAndDescription(
                    title = "In error",
                    description = FieldDescription.Single("Error description"),
                    isError = true,
                )
            }
        }
    }
}
