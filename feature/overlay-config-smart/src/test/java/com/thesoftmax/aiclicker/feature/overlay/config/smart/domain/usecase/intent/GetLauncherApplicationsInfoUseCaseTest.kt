package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.intent

import android.content.ComponentName
import android.os.Build

import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationInfo
import com.thesoftmax.aiclicker.feature.overlay.config.smart.utils.TestAndroidApplicationsRepository

import io.mockk.mockk

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class GetLauncherApplicationsInfoUseCaseTest {

    private val applicationsRepository = TestAndroidApplicationsRepository()

    @Test
    fun `no launcher applications`() = runTest {
        assertTrue(createUseCase().invoke().isEmpty())
    }

    @Test
    fun `applications are sorted by name ignoring the case`() = runTest {
        applicationsRepository.testApplications = listOf(
            AndroidApplicationInfo(ComponentName("com.c", "Main"), "camera", mockk()),
            AndroidApplicationInfo(ComponentName("com.b", "Main"), "Browser", mockk()),
            AndroidApplicationInfo(ComponentName("com.a", "Main"), "Agenda", mockk()),
        )

        assertEquals(listOf("Agenda", "Browser", "camera"), createUseCase().invoke().map { it.name })
    }

    private fun TestScope.createUseCase() =
        GetLauncherApplicationsInfoUseCase(applicationsRepository, UnconfinedTestDispatcher(testScheduler))
}
