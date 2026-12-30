package com.thesoftmax.aiclicker.core.common.designsystem.components.lists

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection

/**
 * Places the children like [Arrangement.SpaceBetween], but reports [minSpacing] as its spacing. With
 * [GridCells.FixedSize], the grid fits as many columns as possible while keeping at least [minSpacing] between them,
 * and the columns span the whole width even when a line isn't full.
 */
class SpaceBetweenArrangement(private val minSpacing: Dp) : Arrangement.Horizontal {

    override val spacing: Dp
        get() = minSpacing

    override fun Density.arrange(
        totalSize: Int,
        sizes: IntArray,
        layoutDirection: LayoutDirection,
        outPositions: IntArray,
    ) {
        with(Arrangement.SpaceBetween) { arrange(totalSize, sizes, layoutDirection, outPositions) }
    }

    override fun hashCode(): Int = minSpacing.hashCode()

    override fun equals(other: Any?): Boolean = other is SpaceBetweenArrangement && minSpacing == other.minSpacing
}
