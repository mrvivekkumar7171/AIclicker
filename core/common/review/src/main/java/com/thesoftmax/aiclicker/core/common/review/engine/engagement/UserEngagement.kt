package com.thesoftmax.aiclicker.core.common.review.engine.engagement

import com.thesoftmax.aiclicker.core.base.extensions.trim
import com.thesoftmax.aiclicker.core.common.review.engine.session.UserSession

internal fun List<UserSession>.isUserEngaged(): Boolean {
    val shortSessionEngagement = verifyEngagement(
        durationRange = SHORT_SESSION_DURATION_MS_RANGE,
        sessionCount = SHORT_SESSION_COUNT_ENGAGEMENT_THRESHOLD,
    )

    val longSessionEngagement = verifyEngagement(
        durationRange = LONG_SESSION_DURATION_MS_RANGE,
        sessionCount = LONG_SESSION_COUNT_ENGAGEMENT_THRESHOLD,
    )

    return shortSessionEngagement || longSessionEngagement
}

private fun List<UserSession>.verifyEngagement(durationRange: LongRange, sessionCount: Int): Boolean {
    // Get all session in the correct duration range, ordered from recent to old.
    // It will contain the [sessionCount] most recent user sessions
    val sessions = filter { it.durationMs in durationRange }
        .sortedByDescending { it.timestamp }
        .trim(sessionCount)

    // Not enough sessions
    if (sessions.size < sessionCount) return false
    // Sessions are not closed enough to be considered a streak
    if ((sessions.first().timestamp - sessions.last().timestamp) > ENGAGEMENT_PERIOD_DURATION_MS) return false
    // Session streak is not recent enough
    if (sessions.first().timestamp + MAX_ENGAGEMENT_AGE_MS < System.currentTimeMillis()) return false

    return true
}
