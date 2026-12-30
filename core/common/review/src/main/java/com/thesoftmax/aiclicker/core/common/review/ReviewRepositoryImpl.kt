package com.thesoftmax.aiclicker.core.common.review

import android.content.Context

import com.thesoftmax.aiclicker.core.base.Dumpable
import com.thesoftmax.aiclicker.core.base.addDumpTabulationLvl
import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.base.dumpWithTimeout
import com.thesoftmax.aiclicker.core.common.review.data.ReviewDataSource
import com.thesoftmax.aiclicker.core.common.review.engine.engagement.isUserEngaged
import com.thesoftmax.aiclicker.core.common.review.engine.scheduling.isLastReviewRequestOldEnough
import com.thesoftmax.aiclicker.core.common.review.engine.session.UserSessionsRecorder

import dagger.hilt.android.qualifiers.ApplicationContext

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.PrintWriter

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class ReviewRepositoryImpl @Inject constructor(
    @ApplicationContext context: Context,
    @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
    private val reviewDataSource: ReviewDataSource,
    private val userSessionsRecorder: UserSessionsRecorder,
) : ReviewRepository, Dumpable {

    private val coroutineScope: CoroutineScope = CoroutineScope(ioDispatcher + SupervisorJob())

    private val isLastReviewRequestOldEnough: Flow<Boolean> =
        reviewDataSource.lastReviewRequestTimestamp().map { lastReviewTs ->
            isLastReviewRequestOldEnough(context, lastReviewTs)
        }

    private val isUserEngaged: Flow<Boolean> =
        reviewDataSource.lastUserSessions().map { lastSessions ->
            lastSessions.isUserEngaged()
        }

    private val isUserCandidateForReview: StateFlow<Boolean> =
        combine(isLastReviewRequestOldEnough, isUserEngaged) { isOldEnough, isEngaged ->
            isOldEnough && isEngaged
        }.stateIn(coroutineScope, SharingStarted.Eagerly, false)


    override fun isUserCandidateForReview(): Boolean =
        isUserCandidateForReview.value

    override fun updateLastReviewRequestTimestamp() {
        coroutineScope.launch {
            reviewDataSource.setLastReviewRequestTimestamp(System.currentTimeMillis())
        }
    }

    override fun onUserSessionStarted(): Unit =
        userSessionsRecorder.startSession()

    override fun onUserSessionStopped(): Unit =
        userSessionsRecorder.stopSession()

    override fun dump(writer: PrintWriter, prefix: CharSequence) {
        super.dump(writer, prefix)
        val contentPrefix = prefix.addDumpTabulationLvl()

        writer.append(contentPrefix)
            .append("- isLastReviewRequestOldEnough=${isLastReviewRequestOldEnough.dumpWithTimeout()}; ")
            .append("isUserEngaged=${isUserEngaged.dumpWithTimeout()}; ")
            .println()
    }
}
