package com.thesoftmax.aiclicker.core.database.serialization

import com.thesoftmax.aiclicker.core.database.entity.CompleteScenario

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromJsonElement

internal class KotlinDeserializer : Deserializer() {

    override fun deserialize(jsonCompleteScenario: JsonObject): CompleteScenario =
        Json.decodeFromJsonElement(jsonCompleteScenario)
}