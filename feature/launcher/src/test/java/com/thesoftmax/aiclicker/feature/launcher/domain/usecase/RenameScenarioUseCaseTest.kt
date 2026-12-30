package com.thesoftmax.aiclicker.feature.launcher.domain.usecase

import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.dumb.domain.IDumbRepository

import io.mockk.coVerify
import io.mockk.mockk

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest

import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RenameScenarioUseCaseTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    private val mockSmartRepository: SmartRepository = mockk(relaxed = true)
    private val mockDumbRepository: IDumbRepository = mockk(relaxed = true)

    private lateinit var useCase: RenameScenarioUseCase

    @Before
    fun setUp() {
        useCase = RenameScenarioUseCase(testDispatcher, mockSmartRepository, mockDumbRepository)
    }

    @Test
    fun `smart scenario is renamed with the smart repository`() = runTest(testDispatcher) {
        useCase(SCENARIO_ID, isSmart = true, NEW_NAME)

        coVerify(exactly = 1) { mockSmartRepository.renameScenario(SCENARIO_ID, NEW_NAME) }
        coVerify(exactly = 0) { mockDumbRepository.renameDumbScenario(any(), any()) }
    }

    @Test
    fun `dumb scenario is renamed with the dumb repository`() = runTest(testDispatcher) {
        useCase(SCENARIO_ID, isSmart = false, NEW_NAME)

        coVerify(exactly = 1) { mockDumbRepository.renameDumbScenario(SCENARIO_ID, NEW_NAME) }
        coVerify(exactly = 0) { mockSmartRepository.renameScenario(any(), any()) }
    }
}

private const val SCENARIO_ID = 42L
private const val NEW_NAME = "New name"
