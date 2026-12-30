package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain

import android.content.Context
import android.os.Build

import androidx.core.content.edit

import com.thesoftmax.aiclicker.core.domain.model.action.intent.IntentTarget
import com.thesoftmax.aiclicker.feature.overlay.config.smart.utils.TestThirdPartyRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.utils.getEventConfigPreferences
import com.thesoftmax.aiclicker.feature.overlay.config.smart.utils.getIntentTargetConfig
import com.thesoftmax.aiclicker.feature.overlay.config.smart.utils.putIntentTargetConfig

import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class EditionDefaultValuesTest {

    private val context: Context = RuntimeEnvironment.getApplication()
    private val thirdPartyRepository = TestThirdPartyRepository()
    private val defaultValues = EditionDefaultValues()

    @Test
    fun `first intent starts an application`() {
        assertEquals(IntentTarget.START_APP, intentTarget())
    }

    @Test
    fun `last target is used`() {
        thirdPartyRepository.connectors.values.forEach { it.testPackage = "com.example.app" }

        IntentTarget.entries.forEach { target ->
            saveTarget(target)

            assertEquals(target, context.getEventConfigPreferences().getIntentTargetConfig())
            assertEquals(target, intentTarget())
        }
    }

    @Test
    fun `last target is not used when its app is not installed`() {
        IntentTarget.entries.filter { it.app != null }.forEach { target ->
            saveTarget(target)

            assertEquals(IntentTarget.START_APP, intentTarget())
        }
    }

    @Test
    fun `unknown target is not used`() {
        saveTarget(IntentTarget.RAW)
        val preferences = context.getEventConfigPreferences()
        val targetKey = preferences.all.entries.single { it.value == IntentTarget.RAW.name }.key

        preferences.edit { putString(targetKey, "REMOVED_APP") }

        assertEquals(IntentTarget.START_APP, intentTarget())
    }

    private fun intentTarget(): IntentTarget =
        defaultValues.intentTarget(context, thirdPartyRepository)

    private fun saveTarget(target: IntentTarget) {
        context.getEventConfigPreferences().edit { putIntentTargetConfig(target) }
    }
}
