# Elyts — Kotlin / Compose Multiplatform prototype

This is an offline portfolio adaptation of the original client prototype, not the native Android production application or an iOS production release. The repository retains the original multi-module structure and screen implementation where present. It demonstrates home, brands, product-detail views and surrounding navigation, data/domain/presentation boundaries, shared typography, Koin DI and native Swift→Kotlin host integration. Some original navigation destinations were scaffolding and are not represented as a working commercial service.

## Offline adaptations

- Data-source implementations now return small, fictional typed fixtures for catalog categories, home items, brands, product details/sizes and city search. The production endpoints, credential headers and real client API requests are absent. An offline-only HTTP client rejects sends; Android network and location permissions and app links were removed from the app manifest. Device city selection returns a fixed fictional value. There is no checkout, live stock, payment, authentication backend or telemetry.
- Existing Android and Swift entry points are preserved; the Swift AppDelegate calls the generated ComposeApp Kotlin framework's Koin initialization and MainViewController. The iOS native location delegate is replaced by a fixed result and the unrelated notification/analytics Swift package is removed.
- Raster and app-icon images are neutral synthetic placeholders; the original licensed font files are omitted, and the theme uses the system default FontFamily. Generic vector assets and original client source are still subject to the owner's publication-rights review. Do not upload until rights (including remaining artwork, product naming and client code) are confirmed.
- The original Git history, local Gradle settings, signing entitlements and vendored CocoaPods are excluded.

## Run locally

Requires JDK 21, Android SDK 35, Gradle wrapper 8.12 (downloaded by the wrapper if missing); for iOS, a compatible Xcode installation and iOS Simulator.

1. Set Android SDK in a private local.properties or via ANDROID_HOME/ANDROID_SDK_ROOT.
2. Android: open this directory in Android Studio or use `./gradlew :composeApp:assembleDebug`.
3. iOS: open `iosApp/iosApp.xcodeproj`, choose the `iosApp` scheme and a Simulator; the build phase invokes `./gradlew :composeApp:embedAndSignAppleFrameworkForXcode`. Do not deploy to a physical device or publish under the original app identity.
4. On launch, choose the fictional category/city if prompted, inspect the main, brands and product views. Data is intentionally synthetic and photographs absent. Buttons without local implementations are illustrative only.

## Verification notes

- Static review found no active client request patterns or known credential literals in staged text; no live app API calls were made.
- On 2026-12-23, official Gradle 8.12 with JDK 21 ran `./gradlew :composeApp:compileKotlinIosSimulatorArm64 --no-daemon`: **BUILD SUCCESSFUL**, 67 tasks executed. An initial offline attempt failed at dependency resolution; standard dependencies were then fetched from the configured public repositories.
- Xcode 26.2 listed the iosApp target and scheme; project syntax validated using plutil. Xcode Debug build for generic iOS Simulator with `CODE_SIGNING_ALLOWED=NO`: **BUILD SUCCEEDED**. The resulting app uses bundle ID `org.example.catalogdemo`; the Gradle/Xcode build linked both ARM64 and x86_64 frameworks.
- Installed only the neutral demo app on an existing iPhone 17 Pro simulator (iOS 26.2) and verified successful launch: the Swift host rendered the common Kotlin welcome UI with the Russian category choices “Женское” and “Мужское”. The actual screenshot, containing only neutral artwork and those category choices, is shown below. The deeper home/brands/product navigation has not been manually verified; Android build and launch have not been verified. This is not a production release.

![Actual iOS Simulator welcome screen](docs/screenshots/ios-welcome.png)

Published as a portfolio code sample. No general open-source license is asserted. 
