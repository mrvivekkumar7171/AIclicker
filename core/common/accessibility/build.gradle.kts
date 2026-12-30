plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.hilt)
}

android {
    namespace = "com.thesoftmax.aiclicker.core.common.accessibility"
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)

    implementation(project(":core:dumb"))
    implementation(project(":core:smart:domain"))
}
