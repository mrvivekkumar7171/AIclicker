plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.hilt)
    alias(libs.plugins.buzbuz.kotlinSerialization)
}

android {
    namespace = "com.thesoftmax.aiclicker.core.common.navigation"
}

dependencies {
    implementation(libs.androidx.annotation)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.navigation.compose)

    implementation(project(":core:common:base"))
    implementation(project(":core:common:overlays"))
    implementation(project(":core:common:tutorial"))
    implementation(project(":core:smart:domain"))
}
