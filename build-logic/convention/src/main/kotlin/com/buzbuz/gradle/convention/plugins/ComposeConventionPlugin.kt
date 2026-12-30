package com.buzbuz.gradle.convention.plugins

import com.buzbuz.gradle.convention.extensions.androidApp
import com.buzbuz.gradle.convention.extensions.androidLib
import com.buzbuz.gradle.convention.extensions.debugImplementation
import com.buzbuz.gradle.convention.extensions.getLibs
import com.buzbuz.gradle.convention.extensions.implementation
import com.buzbuz.gradle.convention.extensions.plugins

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class ComposeConventionPlugin : Plugin<Project> {

    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        plugins {
            apply(libs.plugins.jetBrains.kotlin.compose)
        }

        androidApp {
            buildFeatures.compose = true
        }

        androidLib {
            buildFeatures.compose = true
        }

        dependencies {
            implementation(platform(libs.getLibrary("androidx.compose.bom")))
            implementation(libs.getLibrary("androidx.compose.runtime"))
            implementation(libs.getLibrary("androidx.compose.ui"))
            implementation(libs.getLibrary("androidx.compose.ui.tooling.preview"))

            debugImplementation(libs.getLibrary("androidx.compose.ui.tooling"))
        }
    }
}
