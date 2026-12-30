package com.thesoftmax.aiclicker.core.common.actions.text

import java.util.regex.Pattern

/**
 * Insert a reference to a counter in this text, replaced by the counter value when the text is used by an action.
 *
 * @param counterName the name of the referenced counter.
 * @param atIndex the index in this text where the reference is inserted. Out of bounds values append it at the end.
 * @return the text with the counter reference.
 */
fun String.appendCounterReference(counterName: String, atIndex: Int = -1): String {
    val reference = "{$counterName}"

    return if (atIndex !in indices) "${this}${reference}"
    else StringBuilder(this).insert(atIndex, reference).toString()
}

/** @return the names of all counters referenced in this text, in order of appearance. */
fun String.findCounterReferences(): List<String> {
    val counterReferences = mutableListOf<String>()
    // Looks for an opening brace {, then captures one or more characters that are NOT closing braces ([^}]+), and
    // finally matches the closing brace }.
    val regex = "\\{([^}]+)\\}"
    val matcher = Pattern.compile(regex).matcher(this)

    while (matcher.find()) {
        // group(0) would be the full match (e.g., "{counterName}")
        // group(1) is the content inside the braces (e.g., "counterName")
        matcher.group(1)?.let { counterName ->
            counterReferences.add(counterName)
        }
    }

    return counterReferences
}

/**
 * Replace the counter references in this text by their values.
 *
 * @param counterToValueMap the value of each counter, by counter name. References to counters not in this map are
 * kept as is.
 * @return the text with the counter values.
 */
fun String.replaceCounterReferences(counterToValueMap: Map<String, Double>): String {
    var result = this
    counterToValueMap.entries.forEach { (counterName, counterValue) ->
        result = result.replace(
            oldValue = "{$counterName}",
            newValue = counterValue.toString()
        )
    }

    return result
}