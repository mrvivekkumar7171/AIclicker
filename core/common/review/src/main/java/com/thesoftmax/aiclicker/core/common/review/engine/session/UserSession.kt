package com.thesoftmax.aiclicker.core.common.review.engine.session

internal data class UserSession(
    val timestamp: Long,
    val durationMs: Long,
)

internal fun List<UserSession>.toPreferences(): Set<String> =
    buildSet {
        this@toPreferences.forEach { userSession ->
            add(userSession.toPreference())
        }
    }

internal fun Set<String>.toUserSessions(): List<UserSession> =
    map { stringSession -> stringSession.toUserSession() }

private fun UserSession.toPreference(): String =
    "$timestamp$FIELD_DELIMITER$durationMs"

private fun String.toUserSession(): UserSession {
    val fields = split(FIELD_DELIMITER)
    if (fields.size != 2) throw IllegalStateException("Invalid user session string $this")

    return UserSession(
        timestamp = fields[0].toLong(),
        durationMs = fields[1].toLong(),
    )
}



private const val FIELD_DELIMITER = "|"
