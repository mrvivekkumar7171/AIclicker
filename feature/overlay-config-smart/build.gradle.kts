plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidCompose)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.hilt)
}

android {
    namespace = "com.thesoftmax.aiclicker.feature.overlay.config.smart"
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)

    implementation(libs.androidx.appCompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.datastore)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.animation)
    implementation(libs.androidx.compose.animation.graphics)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    implementation(project(":core:common:actions"))
    implementation(project(":core:common:base"))
    implementation(project(":core:common:bitmaps"))
    implementation(project(":core:common:designsystem"))
    implementation(project(":core:common:display"))
    implementation(project(":core:common:intents"))
    implementation(project(":core:common:navigation"))
    implementation(project(":core:common:overlays"))
    implementation(project(":core:common:permissions"))
    implementation(project(":core:common:revenue"))
    implementation(project(":core:common:settings"))
    implementation(project(":core:common:tutorial"))
    implementation(project(":core:common:ui"))
    implementation(project(":core:smart:debugging"))
    implementation(project(":core:smart:detection-models"))
    implementation(project(":core:smart:domain"))
    implementation(project(":core:smart:processing"))
}