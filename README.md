# AI Clicker

**AI Clicker** is a modified fork of [Smart AutoClicker (Klick'r)](https://github.com/Nain57/Smart-AutoClicker) by Kevin Buzeau.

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
| `SENTRY_DSN` | *(Optional)* Sentry DSN for crash and error reporting. If omitted, Sentry is disabled and the app still builds and runs normally |

## Local Configuration (`local.properties`)

`local.properties` is gitignored and stores machine-local secrets and build parameters. Add the following keys as needed:

```properties
adsApplicationId=ca-app-pub-XXXXXXXXXXXXXXXX~YYYYYYYYYY
adsUnitId=ca-app-pub-XXXXXXXXXXXXXXXX/YYYYYYYYYY
billingPublicKey=YOUR_GOOGLE_PLAY_LICENSING_PUBLIC_KEY
signingStorePassword=YOUR_STORE_PASSWORD
signingKeyAlias=YOUR_KEY_ALIAS
signingKeyPassword=YOUR_KEY_PASSWORD
# Optional: omit to disable Sentry crash/error reporting
sentryDsn=YOUR_SENTRY_DSN
```

Gradle `-P` command-line properties override values defined in `local.properties` (for example, in CI).

## Credits & License

- **Original work:** Copyright (C) 2025 Kevin Buzeau (and contributors)
- **Original source repository:** https://github.com/Nain57/Smart-AutoClicker

This modified version is distributed under the **GNU General Public License v3.0 (GPL-3.0)**. See [`LICENSE`](LICENSE) or https://www.gnu.org/licenses/gpl-3.0.html for details.
