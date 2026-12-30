package com.thesoftmax.aiclicker.core.common.intents.internal.thirdparty

import android.os.Build

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyRepository

import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltTestApplication
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import javax.inject.Inject

/** Tests the [ThirdPartyRepositoryImpl] with its real bindings, as an app without connector only fails at runtime. */
@HiltAndroidTest
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q], application = HiltTestApplication::class)
class ThirdPartyRepositoryImplTests {

    @get:Rule val hiltRule = HiltAndroidRule(this)

    @Inject lateinit var repository: ThirdPartyRepository
    @Inject lateinit var otherRepository: ThirdPartyRepository

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun `each app has its connector`() = ThirdPartyApp.entries.forEach { app ->
        assertEquals(app, repository.getConnector(app).app)
    }

    @Test
    fun `tasker uses its own protocol`() {
        assertTrue(repository.getConnector(ThirdPartyApp.TASKER) is TaskerConnector)
    }

    @Test
    fun `connectors are kept`() {
        assertSame(repository, otherRepository)
        assertSame(
            repository.getConnector(ThirdPartyApp.MACRODROID),
            otherRepository.getConnector(ThirdPartyApp.MACRODROID),
        )
    }
}
