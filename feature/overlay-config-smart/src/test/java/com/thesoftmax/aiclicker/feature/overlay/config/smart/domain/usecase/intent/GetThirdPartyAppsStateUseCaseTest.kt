package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.intent

import android.content.Context
import android.content.pm.PackageInfo
import android.graphics.drawable.ColorDrawable
import android.os.Build

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyAppStatus
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyMessage
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.intent.ThirdPartyAppState
import com.thesoftmax.aiclicker.feature.overlay.config.smart.utils.TestThirdPartyRepository

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class GetThirdPartyAppsStateUseCaseTest {

    private val context: Context = RuntimeEnvironment.getApplication()
    private val thirdPartyRepository = TestThirdPartyRepository()
    private val useCase = GetThirdPartyAppsStateUseCase(context, UnconfinedTestDispatcher(), thirdPartyRepository)

    @Test
    fun `no state is known before the first refresh`() {
        assertTrue(useCase().value.isEmpty())
    }

    @Test
    fun `refresh gets the state of all apps`() = runTest {
        val status = ThirdPartyAppStatus.NotInstalled(PACKAGE_NAME)
        thirdPartyRepository.getConnector(APP).testStatus = status

        useCase.refresh(withMessages = true)

        assertEquals(ThirdPartyApp.entries.toSet(), useCase().value.keys)
        assertEquals(ThirdPartyAppState(status = status, icon = null, messages = null), state())
    }

    @Test
    fun `refresh updates the known states`() = runTest {
        useCase.refresh(withMessages = false)
        assertEquals(ThirdPartyAppStatus.Ready, state().status)

        thirdPartyRepository.getConnector(APP).testStatus = ThirdPartyAppStatus.NotInstalled(PACKAGE_NAME)
        useCase.refresh(withMessages = false)

        assertEquals(ThirdPartyAppStatus.NotInstalled(PACKAGE_NAME), state().status)
    }

    @Test
    fun `icon of the installed package is provided`() = runTest {
        val icon = ColorDrawable()
        shadowOf(context.packageManager).installPackage(PackageInfo().apply { packageName = PACKAGE_NAME })
        shadowOf(context.packageManager).setApplicationIcon(PACKAGE_NAME, icon)
        thirdPartyRepository.getConnector(APP).testPackage = PACKAGE_NAME

        useCase.refresh(withMessages = false)

        assertSame(icon, state().icon)
    }

    @Test
    fun `installed package is provided`() = runTest {
        thirdPartyRepository.getConnector(APP).testPackage = PACKAGE_NAME

        useCase.refresh(withMessages = false)
        assertEquals(PACKAGE_NAME, state().packageName)

        useCase.refresh(withMessages = true)
        assertEquals(PACKAGE_NAME, state().packageName)

        thirdPartyRepository.getConnector(APP).testPackage = null
        useCase.refresh(withMessages = false)
        assertNull(state().packageName)
    }

    @Test
    fun `there is no icon for a package that is not visible any more`() = runTest {
        thirdPartyRepository.getConnector(APP).testPackage = PACKAGE_NAME

        useCase.refresh(withMessages = false)

        assertNull(state().icon)
    }

    @Test
    fun `messages are only requested when needed`() = runTest {
        val messages = listOf(ThirdPartyMessage("Morning routine", "Home"))
        thirdPartyRepository.getConnector(APP).testMessages = messages

        useCase.refresh(withMessages = false)
        assertNull(state().messages)
        assertEquals(0, thirdPartyRepository.getConnector(APP).messagesRequestCount)

        useCase.refresh(withMessages = true)
        assertEquals(messages, state().messages)
    }

    private fun state(): ThirdPartyAppState =
        useCase().value.getValue(APP)
}

private val APP = ThirdPartyApp.entries.first()
private const val PACKAGE_NAME = "com.example.app"
