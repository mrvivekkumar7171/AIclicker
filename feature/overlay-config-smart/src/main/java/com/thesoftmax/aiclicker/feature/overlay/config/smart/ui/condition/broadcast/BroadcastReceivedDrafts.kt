package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.broadcast

import com.thesoftmax.aiclicker.core.domain.model.condition.BroadcastSource
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition

/**
 * The values of the sources that are not selected, kept until the edition of the condition ends.
 * The edited condition only holds the values of the selected one.
 */
internal class BroadcastReceivedDrafts {

    private val drafts: MutableMap<BroadcastSource, TriggerCondition.OnBroadcastReceived> = mutableMapOf()

    /** @return the condition with the last values of this source, or without any if it was never selected. */
    fun switchSource(
        condition: TriggerCondition.OnBroadcastReceived,
        source: BroadcastSource,
    ): TriggerCondition.OnBroadcastReceived {
        if (condition.source == source) return condition

        drafts[condition.source] = condition
        val draft = drafts[source]

        return condition.copy(
            source = source,
            intentAction = draft?.intentAction.orEmpty(),
            appMessage = draft?.appMessage,
        )
    }
}

/** @return the condition with only the values used by its source, as it should be saved. */
internal fun TriggerCondition.OnBroadcastReceived.withSelectedSourceOnly(): TriggerCondition.OnBroadcastReceived =
    if (source.app != null) copy(intentAction = "")
    else copy(appMessage = null)
