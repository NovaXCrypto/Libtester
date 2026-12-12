# Majesti Dash

A minimal Android app that loads a Tapsell interstitial ad and displays it when the user taps the main button.

- Application ID: `com.ebgames.majesti`
- App name: `Majesti Dash`
- Tapsell SDK: `1.4.0-alpha05`
- Minimum Android version: 5.0 (API 21)

## Build

Open this folder as an independent Gradle project in Android Studio, or run:

```bash
gradle :app:assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`. GitHub Actions builds it automatically when files under `MajestiDash/` change and uploads the APK as the `majesti-dash-debug-apk` artifact.

The existing LibTester project at the repository root is kept separate and unchanged.
