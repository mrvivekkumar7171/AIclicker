package com.thesoftmax.aiclicker.core.common.backup.internal.base

import com.thesoftmax.aiclicker.core.common.backup.utils.dumbScenario
import com.thesoftmax.aiclicker.core.common.backup.utils.smartScenario

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ScenarioBackupFilesTests {

    @Test
    fun dumbScenario_backupNames() {
        val scenario = dumbScenario(id = 42L)

        assertEquals("dumb-42", scenario.backupFolderName())
        assertEquals("42.json", scenario.scenarioBackupFileName())
    }

    @Test
    fun smartScenario_backupNames() {
        val scenario = smartScenario(id = 42L)

        assertEquals("42", scenario.backupFolderName())
        assertEquals("42.json", scenario.scenarioBackupFileName())
    }

    @Test
    fun conditionRegex_matchesConditionFiles() {
        val regex = CONDITION_BACKUP_MATCH_REGEX.toRegex()

        assertTrue("42/Condition_123456.png".matches(regex))
        assertTrue("42/Condition_-123456.png".matches(regex))
        assertFalse("42/Condition_123456".matches(regex))
        assertFalse("42/42.json".matches(regex))
        assertFalse("42/Other_123456.png".matches(regex))
    }

    @Test
    fun legacyConditionRegex_matchesLegacyConditionFiles() {
        val regex = LEGACY_CONDITION_BACKUP_MATCH_REGEX.toRegex()

        assertTrue("42/Condition_123456".matches(regex))
        assertTrue("42/Condition_-123456".matches(regex))
        assertFalse("42/Condition_123456.png".matches(regex))
        assertFalse("42/42.json".matches(regex))
    }
}
