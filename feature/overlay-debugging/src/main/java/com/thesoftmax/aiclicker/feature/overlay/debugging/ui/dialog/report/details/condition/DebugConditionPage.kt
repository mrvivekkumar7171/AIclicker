package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.condition

import android.graphics.Bitmap
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.components.scroll.FastScroller
import com.thesoftmax.aiclicker.core.common.designsystem.components.scroll.rememberFastScrollerState
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ScreenPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.feature.overlay.debugging.R

/** The results of the conditions of an event occurrence. */
@Composable
internal fun DebugConditionPage(viewModel: DebugConditionContentViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    DebugConditionContent(uiState = uiState, bitmapProvider = viewModel::getConditionBitmap)
}

/** @param bitmapProvider loads the bitmap of an image condition, null if it can't be loaded. */
@Composable
internal fun DebugConditionContent(
    uiState: DebugConditionContentUiState,
    bitmapProvider: suspend (ScreenCondition.Image) -> Bitmap?,
    modifier: Modifier = Modifier,
) {
    when (uiState) {
        DebugConditionContentUiState.Loading -> Box(modifier = modifier.fillMaxWidth().padding(AiClickerTheme.spacing.xxl)) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }

        is DebugConditionContentUiState.Available -> Box(modifier = modifier, propagateMinConstraints = true) {
            val listState = rememberLazyListState()
            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(horizontal = AiClickerTheme.spacing.l, vertical = AiClickerTheme.spacing.s),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                items(uiState.items, key = { item -> item.key() }) { item ->
                    when (item) {
                        is EventOccurrenceItem.Header -> ExpressionItem(item, Modifier.fillMaxWidth())
                        is EventOccurrenceItem.Screen -> ScreenConditionItem(item, bitmapProvider, Modifier.fillMaxWidth())
                        is EventOccurrenceItem.Trigger -> TriggerConditionItem(item, Modifier.fillMaxWidth())
                        is EventOccurrenceItem.NotEvaluated -> NotEvaluatedConditionItem(item, Modifier.fillMaxWidth())
                    }
                }
            }

            FastScroller(state = rememberFastScrollerState(listState), modifier = Modifier.matchParentSize())
        }
    }
}

@Composable
private fun ExpressionItem(item: EventOccurrenceItem.Header, modifier: Modifier = Modifier) {
    ContentCard(modifier = modifier) {
        Column {
            Text(
                text = stringResource(R.string.item_event_occurrence_details_header_expression),
                style = AiClickerTheme.typography.listItemTitle,
            )
            Text(text = item.conditionExpressionText, style = AiClickerTheme.typography.listItemDescription)
        }
    }
}

@Composable
private fun ScreenConditionItem(
    item: EventOccurrenceItem.Screen,
    bitmapProvider: suspend (ScreenCondition.Image) -> Bitmap?,
    modifier: Modifier = Modifier,
) {
    ContentCard(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            ConditionThumbnail(
                condition = item.condition,
                bitmapProvider = bitmapProvider,
                modifier = Modifier
                    .size(ConditionThumbnailSize)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            )
            Spacer(modifier = Modifier.width(AiClickerTheme.spacing.l))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = item.conditionName,
                        modifier = Modifier.weight(1f).padding(end = AiClickerTheme.spacing.s),
                        style = AiClickerTheme.typography.listItemTitle,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(text = item.durationText, style = MaterialTheme.typography.bodySmall)
                }

                ConditionResultRow(text = item.confidenceText, isValid = item.confidenceValid)
                ConditionResultRow(
                    text = stringResource(R.string.item_event_occurrence_details_image_should_be_detected),
                    isValid = item.shouldDetectedValue,
                )
                ConditionResultRow(
                    text = stringResource(R.string.item_event_occurrence_details_image_fulfilled),
                    isValid = item.isFulfilledValue,
                )
            }
        }
    }
}

@Composable
private fun ConditionResultRow(text: String, isValid: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = text, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
        Icon(
            painter = painterResource(if (isValid) R.drawable.ic_debug_confirm else R.drawable.ic_debug_cancel),
            contentDescription = null,
            modifier = Modifier.size(ResultIconSize),
        )
    }
}

@Composable
private fun ConditionThumbnail(
    condition: ScreenCondition,
    bitmapProvider: suspend (ScreenCondition.Image) -> Bitmap?,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        when (condition) {
            is ScreenCondition.Color -> Box(
                modifier = Modifier
                    .size(ColorIndicatorSize)
                    .border(ColorIndicatorBorderWidth, MaterialTheme.colorScheme.onSurfaceVariant, CircleShape)
                    .padding(ColorIndicatorBorderWidth)
                    .background(Color(condition.color), CircleShape),
            )

            is ScreenCondition.Image -> ConditionBitmap(condition, bitmapProvider)
            is ScreenCondition.Number -> ConditionIcon(R.drawable.ic_condition_number)
            is ScreenCondition.Text -> ConditionIcon(R.drawable.ic_condition_text)
        }
    }
}

@Composable
private fun ConditionIcon(@DrawableRes icon: Int) {
    Icon(painter = painterResource(icon), contentDescription = null, modifier = Modifier.size(ConditionIconSize))
}

@Composable
private fun ConditionBitmap(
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

@Composable
private fun TriggerConditionItem(item: EventOccurrenceItem.Trigger, modifier: Modifier = Modifier) {
    ContentCard(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(item.iconRes),
                contentDescription = null,
                modifier = Modifier.size(ConditionIconSize),
            )
            Spacer(modifier = Modifier.width(AiClickerTheme.spacing.l))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.conditionName,
                    style = AiClickerTheme.typography.listItemTitle,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(text = item.description, style = AiClickerTheme.typography.listItemDescription)
            }
        }
    }
}

@Composable
private fun NotEvaluatedConditionItem(item: EventOccurrenceItem.NotEvaluated, modifier: Modifier = Modifier) {
    ContentCard(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(item.iconRes),
                contentDescription = null,
                modifier = Modifier.size(ConditionIconSize),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.width(AiClickerTheme.spacing.l))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.conditionName,
                    style = AiClickerTheme.typography.listItemTitle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = stringResource(R.string.item_event_occurrence_details_not_evaluated),
                    style = AiClickerTheme.typography.listItemDescription,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

private fun EventOccurrenceItem.key(): String =
    when (this) {
        is EventOccurrenceItem.Header -> "header"
        is EventOccurrenceItem.Screen -> "screen_$id"
        is EventOccurrenceItem.Trigger -> "trigger_$id"
        is EventOccurrenceItem.NotEvaluated -> "not_evaluated_$id"
    }

private sealed interface BitmapState {
    data object Loading : BitmapState
    data object Error : BitmapState
    data class Loaded(val bitmap: ImageBitmap) : BitmapState
}

private val ConditionThumbnailSize = 100.dp
private val ConditionIconSize = 40.dp
private val ColorIndicatorSize = 40.dp
private val ColorIndicatorBorderWidth = 3.dp
private val ResultIconSize = 20.dp

@ScreenPreviews
@Composable
private fun DebugConditionContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            DebugConditionContent(
                uiState = DebugConditionContentUiState.Available(
                    items = listOf(
                        EventOccurrenceItem.Header(conditionExpressionText = "(Reward button AND Every minute) OR Popup"),
                        EventOccurrenceItem.Screen(
                            id = 1L,
                            conditionName = "Reward button",
                            durationText = "0.042s",
                            condition = ScreenCondition.Color(
                                id = Identifier(id = 1L),
                                eventId = Identifier(id = 1L),
                                name = "Reward button",
                                priority = 0,
                                color = android.graphics.Color.RED,
                                detectionArea = android.graphics.Rect(0, 0, 10, 10),
                                threshold = 5,
                                shouldBeDetected = true,
                            ),
                            confidenceText = "Confidence: 98.05/95.00",
                            confidenceValid = true,
                            shouldDetectedValue = true,
                            isFulfilledValue = false,
                        ),
                        EventOccurrenceItem.Trigger(
                            id = 2L,
                            conditionName = "Every minute",
                            iconRes = R.drawable.ic_condition_timer_reached,
                            description = "Timer reached: 1m",
                        ),
                        EventOccurrenceItem.NotEvaluated(
                            id = 3L,
                            conditionName = "Popup",
                            iconRes = R.drawable.ic_condition_image,
                        ),
                    ),
                ),
                bitmapProvider = { null },
            )
        }
    }
}
