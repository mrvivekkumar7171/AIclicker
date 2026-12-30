package com.thesoftmax.aiclicker.core.database.utils

import com.thesoftmax.aiclicker.core.database.entity.CompleteEventEntity
import com.thesoftmax.aiclicker.core.database.entity.CompleteScenario
import com.thesoftmax.aiclicker.core.database.serialization.compat.LegacyEventGroupNames

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.encodeToJsonElement
import kotlinx.serialization.json.jsonObject

internal val NULL_BOOLEAN_JSON_PRIMITIVE = JsonPrimitive(null as Boolean?)
internal val NULL_NUMBER_JSON_PRIMITIVE = JsonPrimitive(null as Long?)
internal val NULL_STRING_JSON_PRIMITIVE = JsonPrimitive(null as String?)

internal inline fun <reified T: Any> T.encodeToJsonObject(): JsonObject =
    Json.encodeToJsonElement(this).jsonObject

internal fun List<JsonObject>.toJsonArray(): JsonArray =
    JsonArray(this)

internal const val TEST_TRIGGER_GROUP_NAME = "Test triggers"
internal const val TEST_SCREEN_GROUP_NAME = "Test screen"
internal val TEST_LEGACY_EVENT_GROUP_NAMES = LegacyEventGroupNames(
    trigger = TEST_TRIGGER_GROUP_NAME,
    screen = TEST_SCREEN_GROUP_NAME,
)

/** @return all events of the scenario, in group order. */
internal fun CompleteScenario.allEvents(): List<CompleteEventEntity> =
    eventGroups.flatMap { completeGroup -> completeGroup.events }
