plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.hilt)
}

android {
    namespace = "com.thesoftmax.aiclicker.core.processing"
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)

    implementation(project(":core:common:actions"))
    implementation(project(":core:common:base"))
    implementation(project(":core:common:bitmaps"))
    implementation(project(":core:common:display"))
    implementation(project(":core:common:intents"))
    implementation(project(":core:common:settings"))
    implementation(project(":core:smart:detection"))
    implementation(project(":core:smart:detection-models"))
    implementation(project(":core:smart:domain"))
}