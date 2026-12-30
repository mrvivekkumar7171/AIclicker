package com.buzbuz.gradle.convention.plugins

import com.buzbuz.gradle.convention.extensions.getLibs
import com.buzbuz.gradle.convention.extensions.implementation
import com.buzbuz.gradle.convention.extensions.plugins
import com.buzbuz.gradle.convention.extensions.protobuf
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class ProtobufConventionPlugin : Plugin<Project> {

    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        plugins {
            apply(libs.plugins.google.protobuf)
        }

        protobuf {
            protoc {
                artifact = "com.google.protobuf:protoc:${libs.versions.protobuf}"
            }

            generateProtoTasks {
                all().forEach { task ->
                    task.builtins {
                        create("java") {
                            option("lite")
                        }
                        create("kotlin") {
                            option("lite")
                        }
                    }
                }
            }
        }

        dependencies {
            implementation(libs.getLibrary("google.protobuf.javalite"))
            implementation(libs.getLibrary("google.protobuf.kotlin.lite"))
        }
    }
}