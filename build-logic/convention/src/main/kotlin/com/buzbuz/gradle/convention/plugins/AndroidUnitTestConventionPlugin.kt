package com.buzbuz.gradle.convention.plugins

import com.buzbuz.gradle.convention.extensions.androidLib
import com.buzbuz.gradle.convention.extensions.getLibs
import com.buzbuz.gradle.convention.extensions.testImplementation

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.withType

class AndroidUnitTestConventionPlugin : Plugin<Project> {

    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        androidLib {
            defaultConfig.testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            testOptions.unitTests.isIncludeAndroidResources = true
            testOptions.targetSdk = libs.versions.android.targetSdk
        }

        tasks.withType<Test>().configureEach {
            failOnNoDiscoveredTests.set(false)
        }

        dependencies {
            testImplementation(libs.getLibrary("junit"))
            testImplementation(libs.getLibrary("androidx.test.core"))
            testImplementation(libs.getLibrary("androidx.test.ext.junit"))
            testImplementation(libs.getLibrary("kotlinx.coroutines.test"))
            testImplementation(libs.getLibrary("mockito.core"))
            testImplementation(libs.getLibrary("mockito.kotlin"))
            testImplementation(libs.getLibrary("mockk.android"))
            testImplementation(libs.getLibrary("robolectric"))
        }
    }
}