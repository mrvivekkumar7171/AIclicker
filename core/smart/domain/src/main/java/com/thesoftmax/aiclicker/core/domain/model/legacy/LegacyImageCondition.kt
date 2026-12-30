package com.thesoftmax.aiclicker.core.domain.model.legacy

/**
 * An image condition whose bitmap is still stored in the legacy raw pixels format.
 *
 * @param id the database identifier of the condition.
 * @param name the name of the condition.
 * @param path the path of the legacy bitmap file.
 * @param width the width of the condition area.
 * @param height the height of the condition area.
 */
data class LegacyImageCondition(
    val id: Long,
    val name: String,
    val path: String,
    val width: Int,
    val height: Int,
)
