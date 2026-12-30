package com.thesoftmax.aiclicker.core.common.backup.internal.base

import java.io.InputStream
import java.io.OutputStream

internal interface ScenarioBackupSerializer<T> {

    /**
     * Serialize a scenario.
     *
     * @param scenarioBackup the scenario backup to serialize.
     * @param outputStream the stream to serialize into.
     */
    fun serialize(scenarioBackup: T, outputStream: OutputStream)

    /**
     * Decode a scenario.
     * A scenario from a newer version or a damaged one is reported in the result, it never throws for those.
     *
     * @param jsonStream the stream to decode from.
     *
     * @return the result of the decoding.
     */
    fun decode(jsonStream: InputStream): ScenarioDecodeResult<T>

}

/** Result of the decoding of a scenario backup json. */
internal sealed interface ScenarioDecodeResult<out T> {

    data class Decoded<T>(val backup: T) : ScenarioDecodeResult<T>

    data class NewerVersion(val version: Int, val scenarioName: String?) : ScenarioDecodeResult<Nothing>

    data class Damaged(val scenarioName: String?) : ScenarioDecodeResult<Nothing>
}
