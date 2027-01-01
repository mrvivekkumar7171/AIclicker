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
privacyPolicyUrl=https://aiclicker.thesoftmax.com/privacy
termsOfServiceUrl=https://aiclicker.thesoftmax.com/terms
signingStorePassword=YOUR_STORE_PASSWORD
signingKeyAlias=YOUR_KEY_ALIAS
signingKeyPassword=YOUR_KEY_PASSWORD
# Optional: omit to disable Sentry crash/error reporting
sentryDsn=YOUR_SENTRY_DSN
```

Gradle `-P` command-line properties override values defined in `local.properties` (for example, in CI).

## Google Play Billing Setup

Create the following products in **Google Play Console** matching `core/common/revenue/src/main/java/com/thesoftmax/aiclicker/core/common/revenue/config/AppConfig.kt`:

### 1. One-Time In-App Product
**Monetize with Play → Products → In-app products → Create product**

| Product ID | Suggested Price | Type |
| --- | --- | --- |
| `aiclicker_pro_lifetime` | `$49.99` | Non-consumable (one-time) |

### 2. Subscriptions
**Monetize with Play → Products → Subscriptions → Create subscription**

| Product ID | Base Plan ID | Billing Period | Suggested Price | Free Trial Offer ID |
| --- | --- | --- | --- | --- |
| `aiclicker_pro_yearly` | `yearly-base` | Yearly | `$29.99/yr` | `trial-7d` (7-day free trial) |
| `aiclicker_pro_monthly` | `monthly-base` | Monthly | `$4.99/mo` | `trial-7d` (7-day free trial) |
| `aiclicker_pro_weekly` | `weekly-base` | Weekly | `$1.99/wk` | `trial-7d` *(set duration to 3 days in Play Console if matching the UI's "3-day free trial" label)* |

For each subscription:
1. Create the subscription with the exact **Product ID** above.
2. Add and **Activate** the base plan with the exact **Base Plan ID**, billing period, and regional pricing.
3. Add and **Activate** a free-trial offer with ID `trial-7d` (eligible: *New customer acquisition*).
4. Save and activate the subscription.

### 3. Play Licensing Public Key
1. In **Google Play Console → Monetize with Play → Monetization setup → Licensing**, copy the Base64-encoded RSA public key.
2. Add it to your gitignored `local.properties`:
   ```properties
   billingPublicKey=<your Play Licensing Key>
   ```
3. For CI/CD releases, add the same value as the `BILLING_PUBLIC_KEY` GitHub Actions secret.

### 4. Testing Purchases
1. Upload a signed build to **Internal testing** (or **Closed testing**) in Play Console — Play Billing only returns real products and prices for builds uploaded to Play Console.
2. Add your Google account under **Play Console → Setup → License testing** so test purchases use a test card and are not charged.
3. Install the app from the testing opt-in link and open **Settings → Subscription** to verify all 4 plans, regional currencies, free trials, and **Restore Purchase**.

## Credits & License

- **Original work:** Copyright (C) 2025 Kevin Buzeau (and contributors)
- **Original source repository:** https://github.com/Nain57/Smart-AutoClicker

This modified version is distributed under the **GNU General Public License v3.0 (GPL-3.0)**. See [`LICENSE`](LICENSE) or https://www.gnu.org/licenses/gpl-3.0.html for details.
