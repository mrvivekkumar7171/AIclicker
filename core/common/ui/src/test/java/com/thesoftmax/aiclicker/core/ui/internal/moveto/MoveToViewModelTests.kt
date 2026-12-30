package com.thesoftmax.aiclicker.core.ui.internal.moveto

import com.thesoftmax.aiclicker.core.ui.navigation.MoveToDialogDestination

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MoveToViewModelTests {

    private lateinit var viewModel: MoveToViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `current index is displayed as a position starting at 1`() = runTest {
        createViewModel(currentIndex = 2, itemCount = 5)
        collectUiState()

        assertEquals(MoveToUiState(position = "3", maxPosition = 5, isPositionValid = true), viewModel.uiState.value)
    }

    @Test
    fun `current index is selected by default`() {
        createViewModel(currentIndex = 2, itemCount = 5)

        assertEquals(2, viewModel.getSelectedIndex())
    }

    @Test
    fun `selected position is converted to an index`() = runTest {
        createViewModel(currentIndex = 0, itemCount = 5)
        collectUiState()

        viewModel.setPosition("5")

        assertEquals("5", viewModel.uiState.value.position)
        assertTrue(viewModel.uiState.value.isPositionValid)
        assertEquals(4, viewModel.getSelectedIndex())
    }

    @Test
    fun `first position is valid`() {
        createViewModel(currentIndex = 3, itemCount = 5)

        viewModel.setPosition("1")

        assertEquals(0, viewModel.getSelectedIndex())
    }

    @Test
    fun `empty position is invalid`() = runTest {
        createViewModel(currentIndex = 0, itemCount = 5)
        collectUiState()

        viewModel.setPosition("")

        assertFalse(viewModel.uiState.value.isPositionValid)
        assertNull(viewModel.getSelectedIndex())
    }

    @Test
    fun `position 0 is invalid`() = runTest {
        createViewModel(currentIndex = 0, itemCount = 5)
        collectUiState()

        viewModel.setPosition("0")

        assertFalse(viewModel.uiState.value.isPositionValid)
        assertNull(viewModel.getSelectedIndex())
    }

    @Test
    fun `position after the last item is invalid`() = runTest {
        createViewModel(currentIndex = 0, itemCount = 5)
        collectUiState()

        viewModel.setPosition("6")

        assertFalse(viewModel.uiState.value.isPositionValid)
        assertNull(viewModel.getSelectedIndex())
    }

    @Test
    fun `position that is not a number is invalid`() = runTest {
        createViewModel(currentIndex = 0, itemCount = 5)
        collectUiState()

        viewModel.setPosition("99999999999")

        assertFalse(viewModel.uiState.value.isPositionValid)
        assertNull(viewModel.getSelectedIndex())
    }

    @Test
    fun `position becomes valid again once corrected`() = runTest {
        createViewModel(currentIndex = 0, itemCount = 5)
        collectUiState()

        viewModel.setPosition("")
        viewModel.setPosition("2")

        assertTrue(viewModel.uiState.value.isPositionValid)
        assertEquals(1, viewModel.getSelectedIndex())
    }

    private fun createViewModel(currentIndex: Int, itemCount: Int) {
        viewModel = MoveToViewModel(
            destination = MoveToDialogDestination(currentIndex = currentIndex, itemCount = itemCount) {},
        )
    }

    private fun TestScope.collectUiState() {
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { viewModel.uiState.collect {} }
    }
}
