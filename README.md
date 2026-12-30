# SDK Ads for Android

Run your own banner, interstitial and rewarded campaigns in Android apps. Set up placements in the [SDK Ads dashboard](https://sdkads.online/login), then adjust ad delivery and frequency without shipping an app update.

**0.11.1** · Android 8.0+ (API 26) · Kotlin · [Release notes](CHANGELOG.md) · [Инструкция на русском](https://sdkads.online/android)

## Android Studio

In `settings.gradle.kts`, add the SDK Ads repository to the existing repository list.

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://sdkads.online/maven") {
            content { includeGroup("online.sdkads") }
        }
    }
}
```

Add the SDK to the app module.

```kotlin
dependencies {
    implementation("online.sdkads:android:0.11.1")
}
```

This repository contains a sample app. The library, sources and checksums are distributed from [SDK Ads Maven](https://sdkads.online/maven/online/sdkads/android/maven-metadata.xml). Optional modules are `android-compose` and `android-admob` in the same group.

## Run the sample

1. Open this folder in Android Studio with JDK 17 and Android SDK 35. The project already declares the repository and dependency.
2. Register the application ID of your test app in SDK Ads. Upload the signed file to the app's HTTPS site, verify it in the dashboard and create placements and an active test campaign for each format.
3. In a separate test project use **Connect** (Подключить) to generate `app/src/main/assets/sdkads.json`. Copy just this local file to `app/src/debug/assets/sdkads.json` in the sample. Set `"testMode": true` at the top level. Do not copy the signed website file in its place.
4. Use the same ID as in your config, replacing the example below. Run the debug build on a test device.

```sh
./gradlew :app:installDebug -PsampleApplicationId=com.example.mytestapp
```

The sample starts without a config and displays instructions. With a config, the initialization provider starts the SDK. [MainActivity](app/src/main/java/online/sdkads/sample/MainActivity.kt) attaches a banner, handles fullscreen results and opens diagnostics.

## Playable interstitials

To offer a game without a reward, choose **Interstitial** and **Game** in the campaign. Set how many seconds the player waits before the close button appears. Call `SDKAds.showInterstitial` as in the sample. The game starts when the ad becomes visible. Completing the task counts in Statistics and grants no reward.

Use a separate rewarded campaign to offer a reward. See the [interactive ad guide](https://sdkads.online/en/docs#games).

## Check delivery

On the first launch, allow time for the signed config to load. Check the app identifier, verification status, placement format and active campaigns if a slot is empty. A no-fill result should let the user continue. Grant a reward only after a successful rewarded completion. Test mode in SDK Ads does not enable test ads in other networks.

The example uses SDK Ads alone. If you also use Appodeal, initialize it separately, handle a network result in your app and report a network impression only after it happens. Review each provider’s consent settings before requesting ads.

[Android guide](https://sdkads.online/en/android) · [Google Play Data safety](https://sdkads.online/en/data-safety) · [Privacy](https://sdkads.online/en/privacy) · [Terms](https://sdkads.online/en/terms)

For integration questions, open an issue with your SDK version, OS version and minimal reproduction. Omit tokens, app keys, device identifiers, configs, full URLs and personal data. See the [commercial notice](LICENSE.md).
