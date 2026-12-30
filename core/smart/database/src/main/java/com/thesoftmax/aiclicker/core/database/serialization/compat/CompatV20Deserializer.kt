package com.thesoftmax.aiclicker.core.database.serialization.compat

import com.thesoftmax.aiclicker.core.base.extensions.getEnum
import com.thesoftmax.aiclicker.core.base.extensions.getInt
import com.thesoftmax.aiclicker.core.base.extensions.getLong
import com.thesoftmax.aiclicker.core.base.extensions.getString
import com.thesoftmax.aiclicker.core.common.actions.text.appendCounterReference
import com.thesoftmax.aiclicker.core.common.actions.text.findCounterReferences
import com.thesoftmax.aiclicker.core.database.entity.ActionEntity
import com.thesoftmax.aiclicker.core.database.entity.ActionType
import com.thesoftmax.aiclicker.core.database.entity.CountersEntity
import com.thesoftmax.aiclicker.core.database.entity.NotificationMessageType
import kotlinx.serialization.json.JsonObject


/** Deserializer for all Json object version below 20. */
internal open class CompatV20Deserializer(
    legacyEventGroupNames: LegacyEventGroupNames,
) : CompatV24Deserializer(legacyEventGroupNames) {

    override fun deserializeLegacyScenario(jsonCompleteScenario: JsonObject): LegacyCompleteScenario =
        super.deserializeLegacyScenario(jsonCompleteScenario)
            .migrateToCounterTable()

    override fun deserializeCounterConditionValue(jsonCounterCondition: JsonObject): Double =
        jsonCounterCondition.getInt("counterValue")?.toDouble() ?: 0.0

    override fun deserializeCounterActionValue(jsonCounterCondition: JsonObject): Double =
        jsonCounterCondition.getInt("counterOperationValue")?.toDouble() ?: 0.0

    override fun deserializeActionNotification(jsonNotification: JsonObject): ActionEntity? {
        val id = jsonNotification.getLong("id", true) ?: return null
        val eventId = jsonNotification.getLong("eventId", true) ?: return null
        val channelImportance = jsonNotification.getInt("notificationImportance") ?: return null

        val notificationMessageType = jsonNotification
            .getEnum<NotificationMessageType>("notificationMessageType") ?: return null
        val notificationMessageText =
            if (notificationMessageType == NotificationMessageType.COUNTER_VALUE) {
                jsonNotification.getString("notificationMessageCounterName")?.let { counterName ->
                    "$counterName = ".appendCounterReference(counterName)
                }
            } else {
                jsonNotification.getString("notificationMessageText")
            }

        return ActionEntity(
            id = id,
            eventId = eventId,
            name = jsonNotification.getString("name") ?: "",
            priority = jsonNotification.getInt("priority")?.coerceAtLeast(0) ?: 0,
            type = ActionType.NOTIFICATION,
            notificationImportance = channelImportance,
            notificationMessageText = notificationMessageText ?: "",
        )
    }


    private fun LegacyCompleteScenario.migrateToCounterTable(): LegacyCompleteScenario =
        copy(
            counters = buildMap {
                events.forEach { (_, actions, conditions) ->
                    actions.forEach { actionItem ->
                        putIfValidCounter(scenario.id, actionItem.action.counterName)
                        putIfValidCounter(scenario.id, actionItem.action.counterOperationCounterName)

                        // We just migrated the format, so it can only contain one counter
                        val counterRefs = actionItem.action.notificationMessageText?.findCounterReferences()
                        if (!counterRefs.isNullOrEmpty()) putIfValidCounter(
                            scenario.id,
                            counterRefs[0],
                        )
                    }

                    conditions.forEach { conditionItem ->
                        putIfValidCounter(scenario.id, conditionItem.counterName)
                        putIfValidCounter(scenario.id, conditionItem.counterOperationCounterName)
                        putIfValidCounter(scenario.id, conditionItem.numberCounterOperationCounterName)
                    }
                }
            }.values.toList()
        )

    private fun MutableMap<String, CountersEntity>.putIfValidCounter(scenarioId: Long, name: String?) {
        if (!name.isNullOrEmpty())
            put(name, CountersEntity(name = name, scenarioId = scenarioId, startingValue = 0.0))
    }
}