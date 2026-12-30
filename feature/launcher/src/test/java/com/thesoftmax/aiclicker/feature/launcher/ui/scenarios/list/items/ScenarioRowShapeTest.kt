package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.items

import org.junit.Assert.assertEquals
import org.junit.Test

class ScenarioRowShapeTest {

    // region first rows

    @Test
    fun `one column has only one first row, after the headers`() {
        assertEquals(listOf(2), getFirstRows(firstScenarioIndex = 2, columnCount = 1).toList())
    }

    @Test
    fun `several columns have one first row each`() {
        assertEquals(listOf(0, 1, 2), getFirstRows(firstScenarioIndex = 0, columnCount = 3).toList())
    }

    // endregion

    // region last rows

    @Test
    fun `one column has only one last row, even if it isn't displayed`() {
        assertEquals(
            setOf(20),
            getLastRows(
                visibleCells = listOf(GridCell(index = 1, lane = 0), GridCell(index = 2, lane = 0)),
                firstScenarioIndex = 1,
                lastIndex = 20,
                columnCount = 1,
            )
        )
    }

    @Test
    fun `several columns have no last rows while the last item isn't displayed`() {
        assertEquals(
            emptySet<Int>(),
            getLastRows(
                visibleCells = listOf(GridCell(index = 1, lane = 0), GridCell(index = 2, lane = 1)),
                firstScenarioIndex = 1,
                lastIndex = 20,
                columnCount = 2,
            )
        )
    }

    @Test
    fun `several columns have one last row each, not always the last items`() {
        // The expanded item 2 is as tall as the items 1, 3 and 4
        assertEquals(
            setOf(2, 4),
            getLastRows(
                visibleCells = listOf(
                    GridCell(index = 1, lane = 0),
                    GridCell(index = 2, lane = 1),
                    GridCell(index = 3, lane = 0),
                    GridCell(index = 4, lane = 0),
                ),
                firstScenarioIndex = 1,
                lastIndex = 4,
                columnCount = 2,
            )
        )
    }

    @Test
    fun `last rows ignore the headers`() {
        assertEquals(
            setOf(2),
            getLastRows(
                visibleCells = listOf(
                    GridCell(index = 0, lane = 0),
                    GridCell(index = 1, lane = 0),
                    GridCell(index = 2, lane = 1),
                ),
                firstScenarioIndex = 2,
                lastIndex = 2,
                columnCount = 2,
            )
        )
    }

    @Test
    fun `last rows ignore the items removed since the last layout`() {
        assertEquals(
            setOf(1, 2),
            getLastRows(
                visibleCells = listOf(
                    GridCell(index = 1, lane = 0),
                    GridCell(index = 2, lane = 1),
                    GridCell(index = 3, lane = 0),
                ),
                firstScenarioIndex = 1,
                lastIndex = 2,
                columnCount = 2,
            )
        )
    }

    // endregion
}
