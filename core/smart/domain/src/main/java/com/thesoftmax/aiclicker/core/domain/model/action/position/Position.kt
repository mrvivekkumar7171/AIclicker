package com.thesoftmax.aiclicker.core.domain.model.action.position

/**
 * A position on the screen for a gesture or a click.
 *
 * The actual screen point is only known at execution time: it is either taken from a detection result or computed
 * from coordinates that can themselves depend on the scenario counters.
 */
sealed interface Position {

    /**
     * The position where a screen condition of the event has been detected.
     *
     * @param target the condition to use.
     */
    data class Condition(
        val target: ConditionTarget,
    ) : Position

    /**
     * A position defined by its coordinates.
     *
     * @param x the horizontal coordinate in px.
     * @param y the vertical coordinate in px.
     */
    data class Coordinates(
        val x: CoordinatesValue,
        val y: CoordinatesValue,
    ) : Position
}