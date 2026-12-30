package com.thesoftmax.aiclicker.core.common.backup.internal.model

import com.thesoftmax.aiclicker.core.common.backup.internal.dumb.DumbScenarioBackup
import com.thesoftmax.aiclicker.core.domain.model.backup.SmartScenarioBackup

/** An importable scenario decoded from a backup. */
internal sealed interface DecodedScenario {

    /** True if the scenario has been created on a device with a different screen size. */
    val screenSizeMismatch: Boolean

    /**
     * @param imageEntries the zip entry names of the condition images of the scenario, mapped to their file name in the
     *   application data directory.
     */
    data class Smart(
        val backup: SmartScenarioBackup,
        val imageEntries: Map<String, String>,
        override val screenSizeMismatch: Boolean,
    ) : DecodedScenario

    data class Dumb(
        val backup: DumbScenarioBackup,
        override val screenSizeMismatch: Boolean,
    ) : DecodedScenario
}
