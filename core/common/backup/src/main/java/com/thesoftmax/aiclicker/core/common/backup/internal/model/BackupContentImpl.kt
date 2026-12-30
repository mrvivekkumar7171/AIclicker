package com.thesoftmax.aiclicker.core.common.backup.internal.model

import com.thesoftmax.aiclicker.core.common.backup.model.BackupContent
import com.thesoftmax.aiclicker.core.common.backup.model.BackupFileInfo
import com.thesoftmax.aiclicker.core.common.backup.model.BackupItem
import com.thesoftmax.aiclicker.core.common.backup.model.ScenarioKey

/**
 * @param decodedScenarios the importable scenarios, so the import only has to extract the images and insert them.
 */
internal class BackupContentImpl(
    override val file: BackupFileInfo,
    override val items: List<BackupItem>,
    val decodedScenarios: Map<ScenarioKey, DecodedScenario>,
) : BackupContent {
    override fun toString(): String = "BackupContent(file=$file, items=$items)"
}
