package com.thesoftmax.aiclicker.core.common.quality.ui

import androidx.lifecycle.ViewModelStore

import com.thesoftmax.aiclicker.core.common.quality.domain.QualityRepository

import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.verify

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AccessibilityTroubleshootingViewModelTest {

    private val isDialogVisible = MutableStateFlow(false)
    private val mockQualityRepository: QualityRepository = mockk {
        every { isTroubleshootingDialogVisible } returns isDialogVisible
        every { onTroubleshootingDialogClosed() } just runs
        every { onTroubleshootingDialogHostCleared() } just runs
    }

    private lateinit var viewModel: AccessibilityTroubleshootingViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        viewModel = AccessibilityTroubleshootingViewModel(mockQualityRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `dialog is hidden when no flow is running`() {
        assertEquals(AccessibilityTroubleshootingUiState.Hidden, viewModel.uiState.value)
    }

    @Test
    fun `dialog is visible when a flow is running`() {
        isDialogVisible.value = true

        assertEquals(AccessibilityTroubleshootingUiState.Visible, viewModel.uiState.value)
    }

    @Test
    fun `dialog is hidden once the flow is over`() {
        isDialogVisible.value = true
        isDialogVisible.value = false

        assertEquals(AccessibilityTroubleshootingUiState.Hidden, viewModel.uiState.value)
    }

    @Test
    fun `closing the dialog notifies the repository`() {
        viewModel.onDialogClosed()

        verify(exactly = 1) { mockQualityRepository.onTroubleshootingDialogClosed() }
    }

    @Test
    fun `clearing the view model notifies the repository`() {
        ViewModelStore().apply {
            put("viewModel", viewModel)
            clear()
        }

        verify(exactly = 1) { mockQualityRepository.onTroubleshootingDialogHostCleared() }
    }
}
