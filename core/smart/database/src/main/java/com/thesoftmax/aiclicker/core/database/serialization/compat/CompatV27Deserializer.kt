package com.thesoftmax.aiclicker.core.database.serialization.compat

import com.thesoftmax.aiclicker.core.base.extensions.getBoolean
import com.thesoftmax.aiclicker.core.base.extensions.getJsonArray
import com.thesoftmax.aiclicker.core.base.extensions.getJsonObject
import com.thesoftmax.aiclicker.core.base.extensions.getLong
import com.thesoftmax.aiclicker.core.database.entity.CompleteScenario

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject

/**
 * Deserializer for the JSON object version 27, with the condition expressions but before the intent targets and the
 * broadcast sources.
 *
 * The scenario has the v28 structure, beside the action `isAdvanced` replaced by the intent target. It is decoded
 * ignoring that field, which is then read from the JSON to convert the intents like the database migration does. See
 * [withLegacyIntents].
 */
internal open class CompatV27Deserializer : CompatV28Deserializer() {

    override fun deserialize(jsonCompleteScenario: JsonObject): CompleteScenario =
        super.deserialize(jsonCompleteScenario)
            .withLegacyIntents(jsonCompleteScenario.getAdvancedIntents())

    private fun JsonObject.getAdvancedIntents(): Set<Long> = buildSet {
        getJsonArray("eventGroups")?.forEach { jsonCompleteGroup ->
            jsonCompleteGroup.jsonObject.getJsonArray("events")?.forEach { jsonCompleteEvent ->
                jsonCompleteEvent.jsonObject.getJsonArray("actions")?.forEach { jsonCompleteAction ->
                    val jsonAction = jsonCompleteAction.jsonObject.getJsonObject("action") ?: return@forEach
                    if (jsonAction.getBoolean("isAdvanced") == true) jsonAction.getLong("id")?.let(::add)
                }
            }
        }
    }
}
