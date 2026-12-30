package com.thesoftmax.aiclicker.core.database.serialization.compat

import com.thesoftmax.aiclicker.core.base.extensions.getInt
import com.thesoftmax.aiclicker.core.base.extensions.getJsonArray
import com.thesoftmax.aiclicker.core.base.extensions.getJsonObject
import com.thesoftmax.aiclicker.core.base.extensions.getLong
import com.thesoftmax.aiclicker.core.database.entity.CompleteScenario

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject

/**
 * Deserializer for the JSON object version 26, with the event groups but before the condition expressions.
 *
 * The scenario has the v27 structure, beside the event `conditionOperator` replaced by the condition expressions. It is
 * decoded ignoring that field, and the operators are then read from the JSON to convert the events like the database
 * migration does. See [withLegacyConditionOperators].
 */
internal class CompatV26Deserializer : CompatV27Deserializer() {

    override fun deserialize(jsonCompleteScenario: JsonObject): CompleteScenario =
        super.deserialize(jsonCompleteScenario)
            .withLegacyConditionOperators(jsonCompleteScenario.getLegacyConditionOperators())

    private fun JsonObject.getLegacyConditionOperators(): Map<Long, Int> = buildMap {
        getJsonArray("eventGroups")?.forEach { jsonCompleteGroup ->
            jsonCompleteGroup.jsonObject.getJsonArray("events")?.forEach { jsonCompleteEvent ->
                val jsonEvent = jsonCompleteEvent.jsonObject.getJsonObject("event") ?: return@forEach
                val eventId = jsonEvent.getLong("id") ?: return@forEach
                jsonEvent.getInt("conditionOperator")?.let { operator -> put(eventId, operator) }
            }
        }
    }
}
