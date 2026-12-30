# AI Clicker

Android automation and auto-clicker application built with Gradle.

## Required GitHub Actions Secrets

You **must** add the following secrets in your GitHub repository settings (**Settings → Secrets and variables → Actions**) for `.github/workflows/release-playstore.yml` to build and sign Play Store releases:

| Secret | Description |
| --- | --- |
| `ADS_APPLICATION_ID` | AdMob App ID (e.g. `ca-app-pub-XXXXXXXXXXXXXXXX~YYYYYYYYYY`) |
| `ADS_UNIT_ID` | AdMob Rewarded Ad Unit ID (e.g. `ca-app-pub-XXXXXXXXXXXXXXXX/YYYYYYYYYY`) |
| `BILLING_PUBLIC_KEY` | Google Play Licensing public key |
| `RELEASE_KEYSTORE` | Base64/ASCII-armored GPG-encrypted upload keystore (`upload-keystore.jks.asc`) |
| `RELEASE_KEYSTORE_PASSPHRASE` | Passphrase used to decrypt `RELEASE_KEYSTORE` |
| `SIGNING_STORE_PASSWORD` | Release keystore store password |
| `SIGNING_KEY_ALIAS` | Release signing key alias |
| `SIGNING_KEY_PASSWORD` | Release signing key password |
| `GOOGLE_SERVICES_JSON` | Contents of Firebase `google-services.json` |

## Local Configuration (`local.properties`)

`local.properties` is gitignored and stores machine-local secrets and build parameters. Add the following keys as needed:

```properties
adsApplicationId=ca-app-pub-XXXXXXXXXXXXXXXX~YYYYYYYYYY
adsUnitId=ca-app-pub-XXXXXXXXXXXXXXXX/YYYYYYYYYY
billingPublicKey=YOUR_GOOGLE_PLAY_LICENSING_PUBLIC_KEY
signingStorePassword=YOUR_STORE_PASSWORD
signingKeyAlias=YOUR_KEY_ALIAS
signingKeyPassword=YOUR_KEY_PASSWORD
```

Gradle `-P` command-line properties override values defined in `local.properties` (for example, in CI).
