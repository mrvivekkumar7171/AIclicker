package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.common

import com.thesoftmax.aiclicker.core.dumb.domain.model.Repeatable

import org.junit.Assert.assertEquals
import org.junit.Test

class RepeatCountUiStateTest {

    @Test
    fun validCount() {
        assertEquals(
            InfiniteValueUiState(value = "5", isInError = false, isInfinite = false),
            repeatable(count = 5, isInfinite = false).toRepeatCountUiState(),
        )
    }

    @Test
    fun invalidCount_isInError() {
        assertEquals(
            InfiniteValueUiState(value = "0", isInError = true, isInfinite = false),
            repeatable(count = 0, isInfinite = false).toRepeatCountUiState(),
        )
    }

    @Test
    fun invalidCount_infinite_isNotInError() {
        assertEquals(
            InfiniteValueUiState(value = "0", isInError = false, isInfinite = true),
            repeatable(count = 0, isInfinite = true).toRepeatCountUiState(),
        )
    }

    @Test
    fun toBoundedInt() {
        assertEquals(12, "12".toBoundedInt(max = 100))
        assertEquals(100, "1000".toBoundedInt(max = 100))
        assertEquals(0, "".toBoundedInt(max = 100))
        assertEquals(0, "abc".toBoundedInt(max = 100))
    }

    @Test
    fun toBoundedLong() {
        assertEquals(12L, "12".toBoundedLong(max = 100))
        assertEquals(100L, "1000".toBoundedLong(max = 100))
        assertEquals(0L, "".toBoundedLong(max = 100))
        assertEquals(0L, "abc".toBoundedLong(max = 100))
    }

    private fun repeatable(count: Int, isInfinite: Boolean): Repeatable =
        object : Repeatable {
            override val repeatCount: Int = count
            override val isRepeatInfinite: Boolean = isInfinite
        }
}
