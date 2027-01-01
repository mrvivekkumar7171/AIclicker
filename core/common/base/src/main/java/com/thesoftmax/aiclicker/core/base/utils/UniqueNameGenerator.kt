package com.thesoftmax.aiclicker.core.base.utils

import java.util.Locale

object UniqueNameGenerator {
    fun nextUniqueName(baseName: String, existingNames: Collection<String>): String {
        val trimmedBase = baseName.trim()
        val normalized = existingNames.map { it.trim().lowercase(Locale.ROOT) }.toSet()
        if (trimmedBase.lowercase(Locale.ROOT) !in normalized) return trimmedBase
        var index = 1
        while ("${trimmedBase}_$index".lowercase(Locale.ROOT) in normalized) {
            index++
        }
        return "${trimmedBase}_$index"
    }

    fun isUnique(name: String, existingNames: Collection<String>, excludeName: String? = null): Boolean {
        val trimmed = name.trim().lowercase(Locale.ROOT)
        val excluded = excludeName?.trim()?.lowercase(Locale.ROOT)
        return existingNames.none { existing ->
            val normalized = existing.trim().lowercase(Locale.ROOT)
            normalized == trimmed && normalized != excluded
        }
    }
}
