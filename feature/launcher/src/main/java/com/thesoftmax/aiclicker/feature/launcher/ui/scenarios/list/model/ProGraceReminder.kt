package com.thesoftmax.aiclicker.feature.launcher.ui.scenarios.list.model

import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProStatus

import kotlin.time.Duration.Companion.days

/**
 * Reminds the user that Google Play can't find their Pro purchase, and that Pro will end at [graceEndMs].
 *
 * @param graceEndMs end of the grace period, in epoch ms.
 */
data class ProGraceReminderUiState(
    val graceEndMs: Long,
)

/**
 * @param dismissedAtMs the last time the user dismissed the reminder, in epoch ms. 0 if never.
 * @return the reminder to display during the last days of the grace period, null if there is none.
 */
internal fun ProStatus.toGraceReminder(dismissedAtMs: Long, nowMs: Long): ProGraceReminderUiState? {
    if (this !is ProStatus.GracePeriod) return null
    if (nowMs < graceEndMs - PRO_GRACE_REMINDER_DURATION_MS) return null
    if (nowMs in dismissedAtMs until dismissedAtMs + PRO_GRACE_REMINDER_DISMISS_DURATION_MS) return null

    return ProGraceReminderUiState(graceEndMs)
}

/** The reminder is displayed during the last days of the grace period only. */
internal val PRO_GRACE_REMINDER_DURATION_MS: Long = 7.days.inWholeMilliseconds
/** Once dismissed, the reminder comes back after this delay. */
internal val PRO_GRACE_REMINDER_DISMISS_DURATION_MS: Long = 1.days.inWholeMilliseconds
