package com.thesoftmax.aiclicker.core.dumb.engine

import com.thesoftmax.aiclicker.core.common.actions.AndroidActionExecutor
import com.thesoftmax.aiclicker.core.common.actions.gesture.builder.AndroidGestureBuilder
import com.thesoftmax.aiclicker.core.common.actions.model.ResolvedFinger
import com.thesoftmax.aiclicker.core.common.actions.utils.getPauseDurationMs
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.core.dumb.domain.model.Repeatable

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

@Singleton
class DumbActionExecutor @Inject constructor(
    private val androidExecutor: AndroidActionExecutor,
) {

    private val random: Random = Random(System.currentTimeMillis())
    private var randomize: Boolean = false

    private var unblockWorkaroundEnabled: Boolean = false

    fun setUnblockWorkaround(isEnabled: Boolean) {
        unblockWorkaroundEnabled = isEnabled
    }

    suspend fun onScenarioLoopFinished() {
        if (unblockWorkaroundEnabled) {
            withContext(Dispatchers.Main) {
                androidExecutor.dispatchPixelWorkaroundGestureIfNeeded()
            }
        }
    }

    suspend fun executeDumbAction(action: DumbAction, randomize: Boolean) {
        this.randomize = randomize
        when (action) {
            is DumbAction.DumbClick -> executeDumbClick(action)
            is DumbAction.DumbGesture -> executeDumbGesture(action)
            is DumbAction.DumbPause -> executeDumbPause(action)
        }
    }

    private suspend fun executeDumbClick(dumbClick: DumbAction.DumbClick) {
        executeRepeatableGesture(dumbClick, dumbClick.name) { gestureBuilder ->
            listOfNotNull(dumbClick.toResolvedFinger(gestureBuilder))
        }
    }

    private suspend fun executeDumbGesture(dumbGesture: DumbAction.DumbGesture) {
        executeRepeatableGesture(dumbGesture, dumbGesture.name) { gestureBuilder ->
            dumbGesture.toResolvedFingers(gestureBuilder)
        }
    }

    private suspend fun executeRepeatableGesture(
        repeatable: Repeatable,
        name: String,
        resolveFingers: (AndroidGestureBuilder) -> List<ResolvedFinger>,
    ) {
        val gestureBuilder = AndroidGestureBuilder(if (randomize) random else null)
        val builtGesture = gestureBuilder.build(resolveFingers(gestureBuilder), name) ?: return

        repeatable.repeat {
            withContext(Dispatchers.Main) {
                androidExecutor.dispatchBuiltGesture(builtGesture)
            }
        }
    }

    private suspend fun executeDumbPause(dumbPause: DumbAction.DumbPause) {
        delay(dumbPause.pauseDurationMs.getPauseDurationMs(random).milliseconds)
    }
}

