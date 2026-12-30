package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty.message

import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.thirdparty.ThirdPartyMessageGroup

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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ThirdPartyMessageSelectionViewModelTest {

    private val groups = listOf(
        ThirdPartyMessageGroup(null, listOf("Alone")),
        ThirdPartyMessageGroup("Home", listOf("Morning routine", "Night mode")),
        ThirdPartyMessageGroup("Work", listOf("Silent mode")),
    )

    private lateinit var viewModel: ThirdPartyMessageSelectionViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        viewModel = ThirdPartyMessageSelectionViewModel(
            ThirdPartyMessageSelectionDestination(
                titleRes = 0,
                messageGroups = groups,
                currentMessage = "Night mode",
                onMessageSelected = {},
            )
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `all messages are displayed and the current one is selected`() = runTest {
        collectUiState()

        assertEquals(ThirdPartyMessageSelectionUiState(groups, "Night mode"), viewModel.uiState.value)
    }

    @Test
    fun `messages are searched by name and groups without result are hidden`() = runTest {
        collectUiState()

        viewModel.updateSearchQuery(" MODE ")

        assertEquals(
            listOf(
                ThirdPartyMessageGroup("Home", listOf("Night mode")),
                ThirdPartyMessageGroup("Work", listOf("Silent mode")),
            ),
            displayedGroups(),
        )

        viewModel.updateSearchQuery("")

        assertEquals(groups, displayedGroups())
    }

    @Test
    fun `there is no group when nothing is found`() = runTest {
        collectUiState()

        viewModel.updateSearchQuery("unknown")

        assertTrue(displayedGroups().isEmpty())
    }

    private fun TestScope.collectUiState() {
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { viewModel.uiState.collect {} }
    }

    private fun displayedGroups(): List<ThirdPartyMessageGroup> =
        checkNotNull(viewModel.uiState.value).groups
}
