package com.thesoftmax.aiclicker.core.ui.composable.brief

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp

/**
 * Content displayed in the gaps around the items of an [ItemBriefScreenOverlay] panel: before the first item, between
 * each pair of consecutive items, and after the last item.
 *
 * The gaps belong to the positions, not to the items: when an item is moved, the gaps stay in place.
 *
 * @param size the size of a gap along the panel scroll axis, used as the spacing between the items.
 * @param content the content of a gap, filling the gap size along the scroll axis and the panel along the other one.
 */
class ItemBriefGaps(
    val size: Dp,
    val content: @Composable (gap: ItemBriefGap) -> Unit,
)

/** A gap around the items of an [ItemBriefScreenOverlay] panel. */
sealed interface ItemBriefGap {

    /** Before the first item. */
    data object Start : ItemBriefGap

    /** Between the item at [previousIndex] and the next one. */
    data class Between(val previousIndex: Int) : ItemBriefGap

    /** After the last item. */
    data object End : ItemBriefGap
}

/**
 * Places the [gaps] over the pager, following its pages as it scrolls. Laid over the pager rather than in its pages so
 * their touches aren't clipped by the page bounds, and so they don't move with the items.
 */
@Composable
internal fun ItemBriefGapsOverlay(
    pagerState: PagerState,
    gaps: ItemBriefGaps,
    orientation: Orientation,
    modifier: Modifier = Modifier,
) {
    val itemCount = pagerState.pageCount

    Layout(
        modifier = modifier.clipToBounds(),
        content = {
            gaps.content(ItemBriefGap.Start)
            for (index in 0 until itemCount - 1) gaps.content(ItemBriefGap.Between(index))
            gaps.content(ItemBriefGap.End)
        },
    ) { measurables, constraints ->
        val gapSize = gaps.size.roundToPx()
        val isVertical = orientation == Orientation.Vertical
        val gapConstraints =
            if (isVertical) Constraints.fixed(constraints.maxWidth, gapSize)
            else Constraints.fixed(gapSize, constraints.maxHeight)
        val placeables = measurables.map { it.measure(gapConstraints) }

        layout(constraints.maxWidth, constraints.maxHeight) {
            val layoutInfo = pagerState.layoutInfo
            val pageSize = layoutInfo.pageSize
            val spacing = layoutInfo.pageSpacing

            // Slot i is the gap before the item i, the last slot is the one after the last item.
            val slotPositions = arrayOfNulls<Int>(placeables.size)
            layoutInfo.visiblePagesInfo.forEach { page ->
                val pageStart = page.offset - layoutInfo.viewportStartOffset
                slotPositions.setIfInRange(page.index, pageStart - (spacing + gapSize) / 2)
                slotPositions.setIfInRange(page.index + 1, pageStart + pageSize + (spacing - gapSize) / 2)
            }

            placeables.forEachIndexed { slot, placeable ->
                val position = slotPositions[slot] ?: return@forEachIndexed
                if (isVertical) placeable.placeRelative(0, position)
                else placeable.placeRelative(position, 0)
            }
        }
    }
}

private fun Array<Int?>.setIfInRange(index: Int, value: Int) {
    if (index in indices) this[index] = value
}
