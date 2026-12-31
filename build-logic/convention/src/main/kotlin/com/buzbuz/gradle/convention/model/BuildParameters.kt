package com.buzbuz.gradle.convention.model

import org.gradle.api.Project
import org.gradle.api.provider.Property

abstract class BuildParameters {

    abstract val rootProject: Property<Project>

    /** Release signing configuration store password. */
    val signingStorePassword: BuildParameter<String> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "signingStorePassword",
            defaultValue = "",
        )
    }

    /** Release signing configuration key alias. */
    val signingKeyAlias: BuildParameter<String> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "signingKeyAlias",
            defaultValue = "",
        )
    }

    /** Release signing configuration key password. */
    val signingKeyPassword: BuildParameter<String> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "signingKeyPassword",
            defaultValue = "",
        )
    }

    /**
     * The devices to use as test device for the User Messaging SDK in debug builds only.
     * To get the ID of a device, launch the app and request the user consent. The device ID will be printed in
     * the logcat; see https://developers.google.com/admob/android/privacy?hl=fr#testing
     */
    val consentTestDevicesIds: BuildParameter<Array<String>> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "consentTestDevicesIds",
            defaultValue = emptyArray(),
        )
    }

    /**
     * The geographical area to use for the User Messaging SDK in debug builds only.
     * Must be one of the values defined in ConsentDebugSettings.DebugGeography:
     *  - DEBUG_GEOGRAPHY_DISABLED: 0
     *  - DEBUG_GEOGRAPHY_EEA:      1
     *  - DEBUG_GEOGRAPHY_NOT_EEA:  2
     */
    val consentTestGeography: BuildParameter<Int> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "consentTestGeography",
            defaultValue = 0,
        )
    }

    /** The identifier for the application for the AdMob SDK */
    val adsApplicationId: BuildParameter<String> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "adsApplicationId",
            defaultValue = "",
        )
    }

    /**
     * The rewarded ad unit ID for the AdMob SDK.
     * Should have the following syntax: ca-app-pub-XXXXXXXXXXXXXXXX/XXXXXXXXXX
     *
     * Note: If you are using the emulator or a physical device defined in adsTestDevicesIds, you can use your
     * production ad unit ID.
     */
    val adsUnitId: BuildParameter<String> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "adsUnitId",
            defaultValue = "",
        )
    }

    /**
     * The devices to use as test device for the AdMob SDK in debug builds only.
     * If you are using your production adsApplicationId, you need to define all your physical test devices here
     * To get the ID of a device, launch the app and goes to the paywall in order to load an ad. The device ID
     * will be printed in the logcat; see https://developers.google.com/admob/android/test-ads?hl=fr#add_your_test_device_programmatically
     */
    val adsTestDevicesIds: BuildParameter<Array<String>> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "adsTestDevicesIds",
            defaultValue = emptyArray(),
        )
    }

    /**
     * The application billing public key.
     *
     * You currently get this from the Google Play developer console under the "Monetization Setup" category
     * in the Licensing area.
     */
    val billingPublicKey: BuildParameter<String> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "billingPublicKey",
            defaultValue = "",
        )
    }

    /** Optional Sentry DSN for crash and error reporting. */
    val sentryDsn: BuildParameter<String> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "sentryDsn",
            defaultValue = "",
        )
    }

    val privacyPolicyUrl: BuildParameter<String> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "privacyPolicyUrl",
            defaultValue = "",
        )
    }

    val termsOfServiceUrl: BuildParameter<String> by lazy {
        BuildParameter(
            rootProject = rootProject.get(),
            name = "termsOfServiceUrl",
            defaultValue = "",
        )
    }
}