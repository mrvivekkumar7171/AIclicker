package com.buzbuz.gradle.convention.plugins

import com.buzbuz.gradle.convention.extensions.getLibs
import com.buzbuz.gradle.convention.extensions.implementation
import com.buzbuz.gradle.convention.extensions.plugins

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class KotlinSerializationConventionPlugin : Plugin<Project> {

    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        plugins {
            apply(libs.plugins.jetBrains.kotlin.serialization)
        }

        dependencies {
            implementation(libs.getLibrary("kotlinx.serialization.json"))
            // Newer opt-in lint check no longer flags the plugin-generated $serializer as InternalSerializationApi usage
            implementation(libs.getLibrary("androidx.annotation.experimental"))
        }
    }
}