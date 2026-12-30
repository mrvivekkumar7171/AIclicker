import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `kotlin-dsl`
}

group = "com.buzbuz.gradle.buildlogic.convention"

// Configure the build-logic plugins to target JDK 17
// This matches the JDK used to build the project, and is not related to what is running on device.
java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}
tasks.withType<KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_21)
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.androidx.room.gradlePlugin)
    compileOnly(libs.google.firebase.crashlytics.gradlePlugin)
    compileOnly(libs.google.gms.gradlePlugin)
    compileOnly(libs.google.protobuf.gradlePlugin)
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}

gradlePlugin {
    plugins {
        register("buildParameters") {
            id = "com.buzbuz.gradle.build.parameters"
            implementationClass = "com.buzbuz.gradle.convention.plugins.BuildParametersPlugin"
        }

        register("androidApplication") {
            id = "com.buzbuz.gradle.android.application"
            implementationClass = "com.buzbuz.gradle.convention.plugins.AndroidApplicationConventionPlugin"
        }

        register("androidLibrary") {
            id = "com.buzbuz.gradle.android.library"
            implementationClass = "com.buzbuz.gradle.convention.plugins.AndroidLibraryConventionPlugin"
        }

        register("androidRoom") {
            id = "com.buzbuz.gradle.android.room"
            implementationClass = "com.buzbuz.gradle.convention.plugins.AndroidRoomConventionPlugin"
        }

        register("androidUnitTest") {
            id = "com.buzbuz.gradle.android.unittest"
            implementationClass = "com.buzbuz.gradle.convention.plugins.AndroidUnitTestConventionPlugin"
        }

        register("androidLocalTest") {
            id = "com.buzbuz.gradle.android.localtest"
            implementationClass = "com.buzbuz.gradle.convention.plugins.AndroidLocalTestConventionPlugin"
        }

        register("androidSigning") {
            id = "com.buzbuz.gradle.android.signing"
            implementationClass = "com.buzbuz.gradle.convention.plugins.AndroidSigningConvention"
        }

        register("crashlytics") {
            id = "com.buzbuz.gradle.crashlytics"
            implementationClass = "com.buzbuz.gradle.convention.plugins.CrashlyticsConventionPlugin"
        }

        register("protobuf") {
            id = "com.buzbuz.gradle.protobuf"
            implementationClass = "com.buzbuz.gradle.convention.plugins.ProtobufConventionPlugin"
        }

        register("androidHilt") {
            id = "com.buzbuz.gradle.android.hilt"
            implementationClass = "com.buzbuz.gradle.convention.plugins.HiltConventionPlugin"
        }

        register("androidCompose") {
            id = "com.buzbuz.gradle.android.compose"
            implementationClass = "com.buzbuz.gradle.convention.plugins.ComposeConventionPlugin"
        }

        register("kotlinSerialization") {
            id = "com.buzbuz.gradle.android.kotlin.serialization"
            implementationClass = "com.buzbuz.gradle.convention.plugins.KotlinSerializationConventionPlugin"
        }
    }
}
