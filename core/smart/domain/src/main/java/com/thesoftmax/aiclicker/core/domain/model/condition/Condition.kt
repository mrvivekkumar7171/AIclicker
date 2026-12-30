package com.thesoftmax.aiclicker.core.domain.model.condition

import androidx.annotation.CallSuper

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.base.interfaces.Completable
import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable
import com.thesoftmax.aiclicker.core.base.interfaces.Prioritizable

sealed class Condition : Identifiable, Completable, Prioritizable {

    abstract val eventId: Identifier
    abstract val name: String
    /** This condition's part of the event conditions expression. */
    abstract val link: ConditionLink

    @CallSuper
    override fun isComplete(): Boolean =
        name.isNotEmpty()

    abstract fun hashCodeNoIds(): Int

    @Suppress("USELESS_CAST") // Yet it is required by Android Studio
    fun copyWithNewId(evtId: Identifier) = when (this) {
        is TriggerCondition.OnBroadcastReceived -> (this as TriggerCondition.OnBroadcastReceived).copy(eventId = evtId)
        is TriggerCondition.OnCounterCountReached -> (this as TriggerCondition.OnCounterCountReached).copy(eventId = evtId)
        is TriggerCondition.OnTimerReached -> (this as TriggerCondition.OnTimerReached).copy(eventId = evtId)
        is ScreenCondition.Color -> (this as ScreenCondition.Color).copy(eventId = evtId)
        is ScreenCondition.Image -> (this as ScreenCondition.Image).copy(eventId = evtId)
        is ScreenCondition.Number -> (this as ScreenCondition.Number).copy(eventId = evtId)
        is ScreenCondition.Text -> (this as ScreenCondition.Text).copy(eventId = evtId)
    }

    @Suppress("USELESS_CAST") // Yet it is required by Android Studio
    fun copyWithLink(link: ConditionLink): Condition = when (this) {
        is TriggerCondition.OnBroadcastReceived -> (this as TriggerCondition.OnBroadcastReceived).copy(link = link)
        is TriggerCondition.OnCounterCountReached -> (this as TriggerCondition.OnCounterCountReached).copy(link = link)
        is TriggerCondition.OnTimerReached -> (this as TriggerCondition.OnTimerReached).copy(link = link)
        is ScreenCondition.Color -> (this as ScreenCondition.Color).copy(link = link)
        is ScreenCondition.Image -> (this as ScreenCondition.Image).copy(link = link)
        is ScreenCondition.Number -> (this as ScreenCondition.Number).copy(link = link)
        is ScreenCondition.Text -> (this as ScreenCondition.Text).copy(link = link)
    }
}