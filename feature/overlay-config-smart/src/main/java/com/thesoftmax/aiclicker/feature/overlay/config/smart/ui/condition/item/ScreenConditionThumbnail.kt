package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.item

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionVisualization

/**
 * A preview of what a screen condition is looking for, centered in the available space.
 *
 * @param bitmapProvider loads the bitmap of an image condition, null if it can't be loaded.
 */
@Composable
fun ScreenConditionThumbnail(
    visualization: ScreenConditionVisualization,
    bitmapProvider: suspend (ScreenCondition.Image) -> Bitmap?,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        when (visualization) {
            is ScreenConditionVisualization.Color -> Box(
                modifier = Modifier
                    .size(ColorIndicatorSize)
                    .border(ColorIndicatorBorderWidth, MaterialTheme.colorScheme.onSurfaceVariant, CircleShape)
                    .padding(ColorIndicatorBorderWidth)
                    .background(Color(visualization.color), CircleShape),
            )

            is ScreenConditionVisualization.Image -> ScreenConditionBitmap(visualization.condition, bitmapProvider)

            is ScreenConditionVisualization.Text -> Text(
                text = visualization.text,
                modifier = Modifier.padding(AiClickerTheme.spacing.xs),
                style = MaterialTheme.typography.labelMedium,
                textAlign = TextAlign.Center,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ScreenConditionBitmap(
    condition: ScreenCondition.Image,
    bitmapProvider: suspend (ScreenCondition.Image) -> Bitmap?,
) {
    val bitmapState by produceState<BitmapState>(BitmapState.Loading, condition.path) {
        value = bitmapProvider(condition)
            ?.let { bitmap -> BitmapState.Loaded(bitmap.asImageBitmap()) }
            ?: BitmapState.Error
    }

    when (val state = bitmapState) {
        BitmapState.Loading -> Unit

        BitmapState.Error -> Icon(
            painter = painterResource(R.drawable.ds_ic_cancel),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
        )

        is BitmapState.Loaded -> Image(
            bitmap = state.bitmap,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit,
        )
    }
}

private sealed interface BitmapState {
    data object Loading : BitmapState
    data object Error : BitmapState
    data class Loaded(val bitmap: ImageBitmap) : BitmapState
}

private val ColorIndicatorSize = 40.dp
private val ColorIndicatorBorderWidth = 3.dp

@ComponentPreviews
@Composable
private fun ScreenConditionThumbnailPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                ScreenConditionThumbnail(
                    visualization = ScreenConditionVisualization.Image(previewImageCondition()),
                    bitmapProvider = { null },
                    modifier = Modifier.size(64.dp),
                )
                ScreenConditionThumbnail(
                    visualization = ScreenConditionVisualization.Color(android.graphics.Color.RED),
                    bitmapProvider = { null },
                    modifier = Modifier.size(64.dp),
                )
                ScreenConditionThumbnail(
                    visualization = ScreenConditionVisualization.Text("Victory"),
                    bitmapProvider = { null },
                    modifier = Modifier.size(64.dp),
                )
            }
        }
    }
}
