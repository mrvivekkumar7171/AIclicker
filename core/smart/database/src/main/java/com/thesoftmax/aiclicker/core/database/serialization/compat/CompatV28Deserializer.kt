package com.thesoftmax.aiclicker.core.database.serialization.compat

import com.thesoftmax.aiclicker.core.base.extensions.getBoolean
import com.thesoftmax.aiclicker.core.base.extensions.getJsonArray
import com.thesoftmax.aiclicker.core.base.extensions.getJsonObject
import com.thesoftmax.aiclicker.core.base.extensions.getLong
import com.thesoftmax.aiclicker.core.database.entity.CompleteScenario
import com.thesoftmax.aiclicker.core.database.serialization.Deserializer

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.jsonObject

/**
 * Deserializer for the JSON object version 28, with the intent targets and the broadcast sources but before the event
 * execution flow.
 *
 * The scenario has the current structure, beside the event `keepDetecting` replaced by the execution flow. It is
 * decoded ignoring that field, which is then read from the JSON to convert the events like the database migration
 * does. See [withLegacyKeepDetecting].
 */
internal open class CompatV28Deserializer : Deserializer() {

    private val json = Json { ignoreUnknownKeys = true }

    override fun deserialize(jsonCompleteScenario: JsonObject): CompleteScenario =
        json.decodeFromJsonElement<CompleteScenario>(jsonCompleteScenario)
            .withLegacyKeepDetecting(jsonCompleteScenario.getKeepDetectingEvents())

    private fun JsonObject.getKeepDetectingEvents(): Set<Long> = buildSet {
        getJsonArray("eventGroups")?.forEach { jsonCompleteGroup ->
            jsonCompleteGroup.jsonObject.getJsonArray("events")?.forEach { jsonCompleteEvent ->
                val jsonEvent = jsonCompleteEvent.jsonObject.getJsonObject("event") ?: return@forEach
                if (jsonEvent.getBoolean("keepDetecting") == true) jsonEvent.getLong("id")?.let(::add)
            }
        }
    }
}
