package com.thesoftmax.aiclicker.feature.overlay.config.dumb.data

import android.content.Context
import android.os.Build

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class DumbEditionPreferencesTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = RuntimeEnvironment.getApplication()
    }

    @Test
    fun noLastValues_defaultsReturned() {
        val preferences = context.getDumbConfigPreferences()

        assertEquals(11L, preferences.getClickPressDurationConfig(11L))
        assertEquals(12, preferences.getClickRepeatCountConfig(12))
        assertEquals(13L, preferences.getClickRepeatDelayConfig(13L))
        assertEquals(14L, preferences.getPauseDurationConfig(14L))
    }

    @Test
    fun lastValues_readBackFromANewPreferencesInstance() {
        context.getDumbConfigPreferences().edit()
            .putClickPressDurationConfig(100L)
            .putClickRepeatCountConfig(5)
            .putClickRepeatDelayConfig(200L)
            .putPauseDurationConfig(300L)
            .commit()

        val preferences = context.getDumbConfigPreferences()

        assertEquals(100L, preferences.getClickPressDurationConfig(11L))
        assertEquals(5, preferences.getClickRepeatCountConfig(12))
        assertEquals(200L, preferences.getClickRepeatDelayConfig(13L))
        assertEquals(300L, preferences.getPauseDurationConfig(14L))
    }

    @Test
    fun lastValues_independentKeys() {
        context.getDumbConfigPreferences().edit()
            .putClickPressDurationConfig(100L)
            .commit()

        val preferences = context.getDumbConfigPreferences()

        assertEquals(100L, preferences.getClickPressDurationConfig(11L))
        assertEquals(13L, preferences.getClickRepeatDelayConfig(13L))
        assertEquals(14L, preferences.getPauseDurationConfig(14L))
    }

    @Test
    fun lastValues_overwritten() {
        context.getDumbConfigPreferences().edit().putPauseDurationConfig(300L).commit()
        context.getDumbConfigPreferences().edit().putPauseDurationConfig(400L).commit()

        assertEquals(400L, context.getDumbConfigPreferences().getPauseDurationConfig(14L))
    }
}
