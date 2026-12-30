package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters

import android.content.Context
import android.os.Build

import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyApp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class ThirdPartyAppTextsTest {

    private val context: Context = RuntimeEnvironment.getApplication()

    @Test
    fun `all apps have all their texts`() {
        ThirdPartyApp.entries.forEach { app ->
            val texts = app.getTexts()

            val textsRes = listOfNotNull(
                texts.nameRes,
                texts.sending.descriptionRes,
                texts.sending.messageLabelRes,
                texts.sending.messageRuleRes,
                texts.sending.extrasDescriptionRes,
                texts.reception.descriptionRes,
                texts.reception.messageLabelRes,
                texts.reception.messageRuleRes,
                texts.reception.extrasDescriptionRes,
            ) + texts.sending.actionStepsRes + texts.reception.actionStepsRes
            textsRes.forEach { textRes -> assertTrue("$app", context.getString(textRes).isNotBlank()) }
        }
    }

    @Test
    fun `apps have different names`() {
        val names = ThirdPartyApp.entries.map { app -> context.getString(app.getTexts().nameRes) }

        assertEquals(names.distinct(), names)
    }
}
