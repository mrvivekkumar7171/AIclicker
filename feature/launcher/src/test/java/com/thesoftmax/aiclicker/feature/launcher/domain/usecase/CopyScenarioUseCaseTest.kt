package com.thesoftmax.aiclicker.feature.launcher.domain.usecase

import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CopyScenarioUseCaseTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val mockSmartRepository: SmartRepository = mockk()
    private val mockDumbRepository: IDumbRepository = mockk()

    private lateinit var useCase: CopyScenarioUseCase

    @Before
    fun setUp() {
        coEvery { mockSmartRepository.addScenarioCopy(any(), any()) } returns true
        coEvery { mockDumbRepository.addDumbScenarioCopy(any<Long>(), any()) } returns true

        useCase = CopyScenarioUseCase(testDispatcher, mockSmartRepository, mockDumbRepository)
    }

    @Test
    fun `smart scenario is copied with the smart repository`() = runTest(testDispatcher) {
        assertTrue(useCase(SCENARIO_ID, isSmart = true, COPY_NAME))

        coVerify(exactly = 1) { mockSmartRepository.addScenarioCopy(SCENARIO_ID, COPY_NAME) }
        coVerify(exactly = 0) { mockDumbRepository.addDumbScenarioCopy(any<Long>(), any()) }
    }

    @Test
    fun `dumb scenario is copied with the dumb repository`() = runTest(testDispatcher) {
        assertTrue(useCase(SCENARIO_ID, isSmart = false, COPY_NAME))

        coVerify(exactly = 1) { mockDumbRepository.addDumbScenarioCopy(SCENARIO_ID, COPY_NAME) }
        coVerify(exactly = 0) { mockSmartRepository.addScenarioCopy(any(), any()) }
    }

    @Test
    fun `smart scenario copy failure is returned`() = runTest(testDispatcher) {
        coEvery { mockSmartRepository.addScenarioCopy(any(), any()) } returns false

        assertFalse(useCase(SCENARIO_ID, isSmart = true, COPY_NAME))
    }

    @Test
    fun `dumb scenario copy failure is returned`() = runTest(testDispatcher) {
        coEvery { mockDumbRepository.addDumbScenarioCopy(any<Long>(), any()) } returns false

        assertFalse(useCase(SCENARIO_ID, isSmart = false, COPY_NAME))
    }
}

private const val SCENARIO_ID = 42L
private const val COPY_NAME = "Copy name"
