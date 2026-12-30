package com.thesoftmax.aiclicker.core.domain.model.action.position


/** A single coordinate of a [Position.Coordinates]. */
sealed interface CoordinatesValue {

    /**
     * A fixed coordinate.
     *
     * @param value the coordinate in px.
     */
    data class Literal(val value: Int) : CoordinatesValue

    /**
     * A coordinate read from a scenario counter at execution time.
     *
     * @param counterName the name of the counter holding the coordinate in px.
     */
    data class Counter(val counterName: String) : CoordinatesValue
}

/** @return the value of this coordinate if it is a [CoordinatesValue.Literal], null if not. */
fun CoordinatesValue.literal(): Int? = (this as? CoordinatesValue.Literal)?.value

/** @return the counter name of this coordinate if it is a [CoordinatesValue.Counter], null if not. */
fun CoordinatesValue.counter(): String? = (this as? CoordinatesValue.Counter)?.counterName
