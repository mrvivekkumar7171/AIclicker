plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidCompose)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.buildParameters)
    alias(libs.plugins.buzbuz.hilt)
    alias(libs.plugins.buzbuz.kotlinSerialization)
}

android {
    namespace = "com.thesoftmax.aiclicker.feature.revenue"

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        buildConfigField("String", "PRIVACY_POLICY_URL", "\"${buildParameters.privacyPolicyUrl.stringValue}\"")
        buildConfigField("String", "TERMS_OF_SERVICE_URL", "\"${buildParameters.termsOfServiceUrl.stringValue}\"")
    }
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)

    implementation(project(":core:common:base"))
    implementation(project(":core:common:navigation"))
    implementation(project(":core:common:quality"))
    implementation(project(":core:common:revenue"))
    implementation(project(":core:common:ui"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.hilt.lifecycle.viewmodel.compose)
    implementation(project(":core:common:designsystem"))

    implementation(libs.google.material)
}
