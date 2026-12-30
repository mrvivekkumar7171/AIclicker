package com.buzbuz.gradle.convention.model

/**
 * An Android SDK version, with its optional minor API level (e.g. "37.2").
 * Minor releases only exist for compileSdk, targetSdk always uses the major API level.
 */
data class AndroidSdkVersion(val major: Int, val minor: Int) {

    companion object {
        fun parse(version: String): AndroidSdkVersion {
            val parts = version.split('.')
            require(parts.size in 1..2) { "Invalid Android SDK version: $version" }

            return AndroidSdkVersion(
                major = parts[0].toInt(),
                minor = parts.getOrNull(1)?.toInt() ?: 0,
            )
        }
    }

    override fun toString(): String = "$major.$minor"
}
