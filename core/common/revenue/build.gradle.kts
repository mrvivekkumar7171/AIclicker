import com.buzbuz.gradle.convention.extensions.buildConfigField
import com.buzbuz.gradle.convention.extensions.manifestPlaceholders

plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.buildParameters)
    alias(libs.plugins.buzbuz.hilt)
}

android {
    namespace = "com.thesoftmax.aiclicker.core.common.revenue"

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        buildConfigField(buildParameters.consentTestDevicesIds)
        buildConfigField(buildParameters.consentTestGeography)
        buildConfigField(buildParameters.adsUnitId)
        buildConfigField(buildParameters.adsTestDevicesIds)
        buildConfigField(buildParameters.billingPublicKey)

        manifestPlaceholders(buildParameters.adsApplicationId)
    }
}

dependencies {
    implementation(libs.android.billingClient)
    implementation(libs.android.billingClient.ktx)
    implementation(libs.google.userMessaging)
    implementation(libs.google.gms.ads)
    implementation(libs.facebook.mediation)
    implementation(libs.unity.mediation)
    implementation(libs.unity.ads)
    implementation(libs.androidx.datastore)

    implementation(project(":core:common:base"))
    implementation(project(":core:common:quality"))

    testImplementation(libs.kotlinx.coroutines.test)
}