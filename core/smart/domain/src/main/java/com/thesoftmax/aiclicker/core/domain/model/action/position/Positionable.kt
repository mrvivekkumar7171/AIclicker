package com.thesoftmax.aiclicker.core.domain.model.action.position


/** A motion that brings the finger to a position on the screen. */
interface Positionable {
    /** The position of the finger at the end of the motion. */
    val position: Position
    /** The offset in px added to [position] once it is resolved. */
    val offset: Position
}