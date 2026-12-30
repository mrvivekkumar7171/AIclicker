package com.buzbuz.gradle.convention.plugins

import com.buzbuz.gradle.convention.extensions.androidLib
import com.buzbuz.gradle.convention.extensions.getLibs
import com.buzbuz.gradle.convention.extensions.androidTestImplementation

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class AndroidLocalTestConventionPlugin : Plugin<Project> {

    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        androidLib {
            defaultConfig.testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            testOptions.unitTests.isIncludeAndroidResources = true
        }

        dependencies {
            androidTestImplementation(libs.getLibrary("junit"))
            androidTestImplementation(libs.getLibrary("androidx.test.core"))
            androidTestImplementation(libs.getLibrary("androidx.test.ext.junit"))
            androidTestImplementation(libs.getLibrary("androidx.test.runner"))
            androidTestImplementation(libs.getLibrary("androidx.test.rules"))
            androidTestImplementation(libs.getLibrary("kotlinx.coroutines.test"))
        }
    }
}