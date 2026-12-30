import org.jetbrains.kotlin.gradle.dsl.JvmTarget

/** KSP processor generating the Hilt bindings of the @OverlayViewModel classes, see OverlayViewModelProcessor. */
plugins {
    alias(libs.plugins.jetbrainsKotlinJvm)
}

java {
    sourceCompatibility = JavaVersion.toVersion(libs.versions.java.get())
    targetCompatibility = JavaVersion.toVersion(libs.versions.java.get())
}

kotlin {
    compilerOptions.jvmTarget.set(JvmTarget.fromTarget(libs.versions.java.get()))
}

dependencies {
    implementation(libs.google.ksp.api)
}
