# Majesti Dash

React Native Android app using the official Tapsell Mediation React Native SDK.

## Build locally

1. Install Node.js 22.11+, Java 17, Android SDK 35 and NDK 25.1.8937393.
2. Run `npm install` in this folder.
3. Run `npx tapsell configure-android`.
4. Install Gradle 8.10.2 and run `gradle :app:assembleDebug` from the `android` folder.

The app requests an Interstitial ad after the request button is tapped. Request errors and ad callbacks are shown in the app and written to the React Native console.
