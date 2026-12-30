package com.thesoftmax.aiclicker.core.common.backup.internal.smart

import com.thesoftmax.aiclicker.core.common.backup.internal.base.ScenarioBackupSerializer
import com.thesoftmax.aiclicker.core.common.backup.internal.base.ScenarioDecodeResult
import com.thesoftmax.aiclicker.core.domain.model.backup.SmartScenarioBackup
import com.thesoftmax.aiclicker.core.domain.model.backup.SmartScenarioBackupDecodeResult
import com.thesoftmax.aiclicker.core.domain.SmartScenarioBackupCodec

import java.io.InputStream
import java.io.OutputStream

/** Serializer/Deserializer for smart scenarios, delegating the backup format to the [SmartScenarioBackupCodec]. */
internal class ScenarioSerializer(
    private val codec: SmartScenarioBackupCodec,
) : ScenarioBackupSerializer<SmartScenarioBackup> {

    override fun serialize(scenarioBackup: SmartScenarioBackup, outputStream: OutputStream) =
        codec.encode(scenarioBackup, outputStream)

    override fun decode(jsonStream: InputStream): ScenarioDecodeResult<SmartScenarioBackup> =
        when (val result = codec.decode(jsonStream)) {
            is SmartScenarioBackupDecodeResult.Decoded -> ScenarioDecodeResult.Decoded(result.backup)
            is SmartScenarioBackupDecodeResult.NewerVersion ->
                ScenarioDecodeResult.NewerVersion(result.version, result.scenarioName)
            is SmartScenarioBackupDecodeResult.Unreadable -> ScenarioDecodeResult.Damaged(result.scenarioName)
        }
}
