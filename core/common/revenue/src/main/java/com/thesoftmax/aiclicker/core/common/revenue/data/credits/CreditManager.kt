package com.thesoftmax.aiclicker.core.common.revenue.data.credits

import androidx.annotation.VisibleForTesting
import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CreditManager @Inject constructor(
    private val storage: CreditStorage,
) {

    @VisibleForTesting
    internal var currentTimeMs: () -> Long = System::currentTimeMillis

    private val lock = Any()
    private val batches = mutableListOf<CreditBatch>()
    private val adTimestamps = mutableListOf<Long>()
    private var adFreeUntilMs: Long = 0L

    private val _creditStatus = MutableStateFlow(CreditStatus())
    val creditStatus: StateFlow<CreditStatus> = _creditStatus.asStateFlow()

    init {
        loadFromStorage()
        refreshStatus()
    }

    fun refreshStatus(): CreditStatus = synchronized(lock) {
        val now = currentTimeMs()
        val changed = pruneExpiredLocked(now)
        if (changed) saveToStorageLocked()
        emitStatusLocked(now)
    }

    fun canWatchAd(): Boolean = synchronized(lock) {
        val now = currentTimeMs()
        if (pruneExpiredLocked(now)) saveToStorageLocked()
        val status = emitStatusLocked(now)
        status.canWatchAd
    }

    fun recordRewardedAdEarned(): CreditStatus = synchronized(lock) {
        val now = currentTimeMs()
        pruneExpiredLocked(now)
        adTimestamps.add(now)
        batches.add(
            CreditBatch(
                id = UUID.randomUUID().toString(),
                earnedAtMs = now,
                expiresAtMs = Long.MAX_VALUE,
            )
        )
        saveToStorageLocked()
        emitStatusLocked(now)
    }

    fun activateAdFreeDay(): Boolean = synchronized(lock) {
        val now = currentTimeMs()
        pruneExpiredLocked(now)
        if (batches.size < AppConfig.CREDITS_REQUIRED_FOR_DAY) {
            saveToStorageLocked()
            emitStatusLocked(now)
            return false
        }

        batches.sortWith(compareBy<CreditBatch> { it.earnedAtMs }.thenBy { it.expiresAtMs })
        repeat(AppConfig.CREDITS_REQUIRED_FOR_DAY) {
            batches.removeAt(0)
        }
        adFreeUntilMs = now + AppConfig.AD_FREE_PASS_DURATION_MS
        saveToStorageLocked()
        emitStatusLocked(now)
        true
    }

    fun consumeCreditsIfAvailableForPlayback(): Boolean = synchronized(lock) {
        val now = currentTimeMs()
        if (pruneExpiredLocked(now)) saveToStorageLocked()
        if (adFreeUntilMs > now) {
            emitStatusLocked(now)
            return true
        }
        activateAdFreeDay()
    }

    private fun pruneExpiredLocked(now: Long): Boolean {
        val windowStart = now - AppConfig.AD_WINDOW_DURATION_MS
        val timestampsRemoved = adTimestamps.removeAll { it <= windowStart }
        val adFreeExpired = adFreeUntilMs in 1..now
        if (adFreeExpired) adFreeUntilMs = 0L
        return timestampsRemoved || adFreeExpired
    }

    private fun emitStatusLocked(now: Long): CreditStatus {
        val lastWatched = adTimestamps.maxOrNull()
        val cooldownRemaining = if (lastWatched != null) {
            (lastWatched + AppConfig.AD_COOLDOWN_MS - now).coerceAtLeast(0L)
        } else {
            0L
        }
        val watchedCount = adTimestamps.size
        val windowResetAt = if (watchedCount >= AppConfig.MAX_ADS_PER_WINDOW) {
            adTimestamps.minOrNull()?.plus(AppConfig.AD_WINDOW_DURATION_MS)
        } else {
            null
        }
        val status = CreditStatus(
            availableCredits = batches.size,
            earliestExpiryMs = null,
            adFreeUntilMs = adFreeUntilMs,
            isAdFreeActive = adFreeUntilMs > now,
            adsWatchedIn12h = watchedCount,
            maxAdsPer12h = AppConfig.MAX_ADS_PER_WINDOW,
            windowResetAtMs = windowResetAt,
            cooldownRemainingMs = cooldownRemaining,
            canWatchAd = watchedCount < AppConfig.MAX_ADS_PER_WINDOW && cooldownRemaining == 0L,
        )
        _creditStatus.value = status
        return status
    }

    private fun loadFromStorage() {
        val raw = storage.readRaw() ?: return
        try {
            val sections = raw.split(SECTION_DELIMITER)
            if (sections.size != 3) return

            adFreeUntilMs = sections[0].toLongOrNull() ?: 0L

            batches.clear()
            if (sections[1].isNotBlank()) {
                sections[1].split(ITEM_DELIMITER).forEach { entry ->
                    val fields = entry.split(FIELD_DELIMITER)
                    if (fields.size == 3) {
                        val earned = fields[1].toLongOrNull()
                        val expires = fields[2].toLongOrNull()
                        if (earned != null && expires != null) {
                            batches.add(CreditBatch(fields[0], earned, expires))
                        }
                    }
                }
            }

            adTimestamps.clear()
            if (sections[2].isNotBlank()) {
                sections[2].split(ITEM_DELIMITER).mapNotNullTo(adTimestamps) { it.toLongOrNull() }
            }
        } catch (_: Exception) {
            batches.clear()
            adTimestamps.clear()
            adFreeUntilMs = 0L
        }
    }

    private fun saveToStorageLocked() {
        val serializedBatches = batches.joinToString(ITEM_DELIMITER) {
            "${it.id}$FIELD_DELIMITER${it.earnedAtMs}$FIELD_DELIMITER${it.expiresAtMs}"
        }
        val serializedTimestamps = adTimestamps.joinToString(ITEM_DELIMITER)
        storage.writeRaw("$adFreeUntilMs$SECTION_DELIMITER$serializedBatches$SECTION_DELIMITER$serializedTimestamps")
    }

    private companion object {
        const val SECTION_DELIMITER = "|"
        const val ITEM_DELIMITER = ";"
        const val FIELD_DELIMITER = ","
    }
}
