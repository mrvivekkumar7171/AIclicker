plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.hilt)
}

android {
    namespace = "com.thesoftmax.aiclicker.feature.review"
}

dependencies {
    implementation(project(":core:common:base"))
    implementation(project(":core:common:navigation"))
    implementation(project(":core:common:review"))

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.google.play.review)
    implementation(project(":core:common:designsystem"))
    implementation(project(":core:common:ui"))
}
