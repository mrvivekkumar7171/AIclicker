package com.thesoftmax.aiclicker.core.common.designsystem.components.buttons

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme


/**
 * Flat and wide button displaying a single icon next to a title. It takes the height of its parent, which should be the
 * one of the title.
 *
 * @param contentDescription read by accessibility services. Null only if the button is described by a nearby text.
 */
@Composable
fun TitleIconButton(
    @DrawableRes icon: Int,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Would make the title as high as the touch target. The touches around the button are still received.
    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
        Surface(
            onClick = onClick,
            modifier = modifier
                .width(AiClickerTheme.dimensions.titleButtonWidth)
                .fillMaxHeight()
                .semantics { role = Role.Button },
            shape = CircleShape,
            color = MaterialTheme.colorScheme.secondaryContainer,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = contentDescription,
                    modifier = Modifier.size(AiClickerTheme.dimensions.titleButtonIconSize),
                )
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun TitleIconButtonPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(modifier = Modifier.padding(AiClickerTheme.spacing.l)) {
                Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
                    Text(text = "Title", modifier = Modifier.weight(1f), style = AiClickerTheme.typography.cardTitle)
                    TitleIconButton(icon = R.drawable.ds_ic_add, contentDescription = null, onClick = {})
                }
            }
        }
    }
}
