package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame

/**
 * Distinguishes the target types that can appear in a [TutorialSubject.Game].
 *
 * [QuickClickGameRules] returns a map keyed by this enum to specify which targets are active and
 * where they are positioned. The feature layer uses it to render and colour the targets correctly.
 */
enum class QuickClickGameTargetType {
    IMAGE_BLUE,
    IMAGE_RED,
    IMAGE_GREEN,
    IMAGE_YELLOW,
    NUMBER,
    TEXT_DAY,
    TEXT_GOODBYE,
    TEXT_HELLO,
    TEXT_NIGHT,
}