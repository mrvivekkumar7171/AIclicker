plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidRoom)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.kotlinSerialization)
    alias(libs.plugins.buzbuz.hilt)
}

android {
    namespace = "com.thesoftmax.aiclicker.core.dumb"

    sourceSets {
        getByName("test") {
            // Adds exported schema location as test app assets.
            assets.directories.add("$projectDir/schemas")
        }
    }
}

dependencies {
    implementation(project(":core:common:actions"))
    implementation(project(":core:common:base"))
    implementation(project(":core:common:settings"))

    testImplementation(libs.androidx.room.testing)
}