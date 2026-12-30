package com.thesoftmax.aiclicker.core.database.serialization.compat

import com.thesoftmax.aiclicker.core.base.extensions.getBoolean
import com.thesoftmax.aiclicker.core.base.extensions.getInt
import com.thesoftmax.aiclicker.core.database.entity.ActionEntity
import com.thesoftmax.aiclicker.core.database.entity.ClickPositionType
import com.thesoftmax.aiclicker.core.database.entity.ConditionEntity

import kotlinx.serialization.json.JsonObject

/** Deserializer for all Json object version below 11. */
internal open class CompatV11Deserializer(
    legacyEventGroupNames: LegacyEventGroupNames,
) : CompatV13Deserializer(legacyEventGroupNames) {

    override fun deserializeScenarioDetectionQuality(jsonScenario: JsonObject): Int =
        super.deserializeScenarioDetectionQuality(jsonScenario) + 600

    /**
     * Before v11, they were no condition attached when selecting this clickOnCondition. Starting with v11,
     * condition id is attached and position type is clearly defined. To fix this, we search for the first condition
     * that should be detected.
     */
    override fun deserializeActionClick(
        jsonClick: JsonObject,
        eventConditions: List<ConditionEntity>,
        conditionsOperator: Int,
    ): ActionEntity? {
        val clickOnCondition = jsonClick.getBoolean("clickOnCondition") ?: return null

        return if (clickOnCondition) {
            deserializeLegacyClick(
                jsonClick = jsonClick,
                positionType = ClickPositionType.ON_DETECTED_CONDITION,
                clickOnConditionId = eventConditions.find { it.shouldBeDetected == true }?.id,
            )
        } else {
            deserializeLegacyClick(
                jsonClick = jsonClick,
                positionType = ClickPositionType.USER_SELECTED,
                x = jsonClick.getInt("x", true) ?: return null,
                y = jsonClick.getInt("y", true) ?: return null,
            )
        }
    }

}