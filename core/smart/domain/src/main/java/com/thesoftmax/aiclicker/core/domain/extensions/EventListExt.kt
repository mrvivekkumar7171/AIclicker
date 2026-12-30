package com.thesoftmax.aiclicker.core.domain.extensions

import com.thesoftmax.aiclicker.code.smart.detectionmodels.text.domain.OCRAlphabet
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.event.Event


fun List<Event>.getAllOCRAlphabets(): Set<OCRAlphabet> =
    buildSet {
        this@getAllOCRAlphabets.forEach { event ->
            event.conditions.forEach { condition ->
                if (condition is ScreenCondition.Text) add(condition.alphabet)
                if (condition is ScreenCondition.Number) add(OCRAlphabet.LATIN)
            }
        }
    }