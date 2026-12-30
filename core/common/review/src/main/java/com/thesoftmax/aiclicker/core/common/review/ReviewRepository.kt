package com.thesoftmax.aiclicker.core.common.review

import com.thesoftmax.aiclicker.core.base.Dumpable
import com.thesoftmax.aiclicker.core.base.addDumpTabulationLvl

import java.io.PrintWriter


interface ReviewRepository : Dumpable {

    fun isUserCandidateForReview(): Boolean
    fun updateLastReviewRequestTimestamp()

    fun onUserSessionStarted()
    fun onUserSessionStopped()

    override fun dump(writer: PrintWriter, prefix: CharSequence) {
        val contentPrefix = prefix.addDumpTabulationLvl()

        writer.apply {
            append(prefix).println("* ReviewRepository:")
            append(contentPrefix)
                .append("- isUserCandidateForReview=${isUserCandidateForReview()}; ")
                .println()
        }
    }
}
