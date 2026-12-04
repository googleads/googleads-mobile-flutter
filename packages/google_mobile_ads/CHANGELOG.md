## 9.3.0
* Exclude GMA Next-Gen SDK when using the legacy Play Services SDK on Android. [PR 1567](https://github.com/googleads/googleads-mobile-flutter/pull/1567)
* Expose mediation adapter error on `AdError` for Next-Gen show failures on Android. [PR 1552](https://github.com/googleads/googleads-mobile-flutter/pull/1552)
* Added exclusion rules for Play Services classes on Android. [PR 1542](https://github.com/googleads/googleads-mobile-flutter/pull/1542)
* Set plugin and `requestAgent` on init, native, and preloader for Next-Gen SDK on Android. [PR 1556](https://github.com/googleads/googleads-mobile-flutter/pull/1556)
* Fixes `flutter analyze` failures on Flutter. [PR 1544](https://github.com/googleads/googleads-mobile-flutter/pull/1544)
* Report banner load failures to Dart on Android Next-Gen SDK. [PR 1538](https://github.com/googleads/googleads-mobile-flutter/pull/1538)
* Pass adaptive `AdSize` through to `BannerAdRequest` on Android Next-Gen SDK. [PR 1536](https://github.com/googleads/googleads-mobile-flutter/pull/1536)
* Resolve iOS build warnings for `GADPreloadDelegate` conformance and `BOOL` types. [PR 1534](https://github.com/googleads/googleads-mobile-flutter/pull/1534)
* Forward `onAppEvent` for `AdManagerBannerAd` in Next-Gen SDK on Android. [PR 1531](https://github.com/googleads/googleads-mobile-flutter/pull/1531)
* Simplify redundant `adUnitId` null checks in Android Next-Gen `FlutterAdPreloader`. [PR 1519](https://github.com/googleads/googleads-mobile-flutter/pull/1519)
* Populate `responseInfo` on ads returned by `AdPreloader.pollAd`. [PR 1518](https://github.com/googleads/googleads-mobile-flutter/pull/1518)
* Updates GMA Android SDK dependencies ([PR 1561](https://github.com/googleads/googleads-mobile-flutter/pull/1561)):
  * [Google Mobile Ads](https://developers.google.com/admob/android/quick-start) SDK version `25.5.0`.
  * [Google Mobile Ads Next-Gen](https://developers.google.com/admob/android/next-gen/rel-notes) SDK version `1.7.0`.
* Updates GMA [iOS](https://developers.google.com/admob/ios/rel-notes) dependency to `13.13.0` ([PR 1561](https://github.com/googleads/googleads-mobile-flutter/pull/1561)).
* Uses latest UMP SDK:
  * [Android](https://developers.google.com/admob/android/privacy/release-notes) UMP SDK version 4.0.0.
  * [iOS](https://developers.google.com/admob/ios/privacy/download#release_notes) UMP SDK version 3.1.0.

## 9.2.0
* Fixes Large Anchored Banner Size. [PR 1495](https://github.com/googleads/googleads-mobile-flutter/pull/1495)
* iOS `AppStateNotifier` Fix and tests. [PR 1492](https://github.com/googleads/googleads-mobile-flutter/pull/1492)
* Fixes Interface Builder warnings on iOS Fullscreen Native Ad Template. [PR 1491](https://github.com/googleads/googleads-mobile-flutter/pull/1491)
* Make Android `AdInstanceManager` ads map thread-safe and optimize `adId` lookup. [PR 1469](https://github.com/googleads/googleads-mobile-flutter/pull/1469)
* Fixes `AdPreloader` for obfuscated classes. [PR 1496](https://github.com/googleads/googleads-mobile-flutter/pull/1496)
* `onNativeAdLoaded` to use UI thread. [PR 1502](https://github.com/googleads/googleads-mobile-flutter/pull/1502)
* Support `RequestConfiguration` before `initialize()` on Next-Gen SDK on Android. [PR 1513](https://github.com/googleads/googleads-mobile-flutter/pull/1513)
* Adds Empty Error View for Release builds on Android. [PR 1494](https://github.com/googleads/googleads-mobile-flutter/pull/1494)
* Use `equals` for `maxAdContentRating` comparison in Next-Gen SDK on Android. [PR 1514](https://github.com/googleads/googleads-mobile-flutter/pull/1514)
* Fixed Beta headers. [PR 1516](https://github.com/googleads/googleads-mobile-flutter/pull/1516)
* Use registrar `viewController` for UMP consent presentation to support `UIScene`. [PR 1499](https://github.com/googleads/googleads-mobile-flutter/pull/1499)
* Updates GMA Android SDK dependencies:
  * [Google Mobile Ads](https://developers.google.com/admob/android/quick-start) SDK version `25.5.0`.
  * [Google Mobile Ads Next-Gen](https://developers.google.com/admob/android/next-gen/rel-notes) SDK version `1.5.0`.
* Updates GMA [iOS](https://developers.google.com/admob/ios/rel-notes) dependency to `13.11.0`.
* Uses latest UMP SDK:
  * [Android](https://developers.google.com/admob/android/privacy/release-notes) UMP SDK version 4.0.0.
  * [iOS](https://developers.google.com/admob/ios/privacy/download#release_notes) UMP SDK version 3.1.0.

## 9.1.0
* Adding Ad Preloading APIs. [PR 1445](https://github.com/googleads/googleads-mobile-flutter/pull/1445)
* Support `AdManagerBannerAd` recycling by exposing `isMounted`. [PR 1443](https://github.com/googleads/googleads-mobile-flutter/pull/1443)
* Added `setConsentSyncId()` on `ConsentRequestParameters`. [PR 1452](https://github.com/googleads/googleads-mobile-flutter/pull/1452)
* Introduces `ageRestrictedTreatment` property to `RequestConfiguration`. [PR 1455](https://github.com/googleads/googleads-mobile-flutter/pull/1455)
* Null-safe return values across the plugin. [PR 1461](https://github.com/googleads/googleads-mobile-flutter/pull/1461)
* Updates GMA Android SDK dependencies:
  * [Google Mobile Ads](https://developers.google.com/admob/android/quick-start) SDK version `25.4.0`.
  * [Google Mobile Ads Next-Gen](https://developers.google.com/admob/android/next-gen/rel-notes) SDK version `1.3.1`.
* Updates GMA [iOS](https://developers.google.com/admob/ios/rel-notes) dependency to `13.7.0`.
* Uses latest UMP SDK:
  * [Android](https://developers.google.com/admob/android/privacy/release-notes) UMP SDK version 4.0.0.
  * [iOS](https://developers.google.com/admob/ios/privacy/download#release_notes) UMP SDK version 3.1.0.

## 9.0.0
* Resolves pending start/stop method channel futures in AppStateNotifier Android. [PR 1438](https://github.com/googleads/googleads-mobile-flutter/pull/1438)
* Updates GMA Android SDK dependencies:
  * [Google Mobile Ads](https://developers.google.com/admob/android/quick-start) SDK version `25.3.0`.
  * [Google Mobile Ads Next-Gen](https://developers.google.com/admob/android/next-gen/rel-notes) SDK version `1.1.0`.
* Updates GMA [iOS](https://developers.google.com/admob/ios/rel-notes) dependency to `13.3.0`.
* Uses latest UMP SDK:
  * [Android](https://developers.google.com/admob/android/privacy/release-notes) UMP SDK version 4.0.0.
  * [iOS](https://developers.google.com/admob/ios/privacy/download#release_notes) UMP SDK version 3.1.0.

## 8.0.0
* Updates minimum Flutter SDK to 3.38.1
* Updates Dart SDK low bound to 3.10.0.
* Adds Swift Package Manager Support for the plugin. [PR 1395](https://github.com/googleads/googleads-mobile-flutter/pull/1395)
* Adds `isCollapsible` API. [FR 1294](https://github.com/googleads/googleads-mobile-flutter/issues/1294)
* Renamed method name to avoid possible name collision. [FR 1394](https://github.com/googleads/googleads-mobile-flutter/issues/1394)
* Migrated to use UISceneDelegate protocol. [Issue 1391](https://github.com/googleads/googleads-mobile-flutter/issues/1391)
* New to Anchored adaptive banner ads:
  * The following APIs have been deprecated for their replacement:
    * The `getCurrentOrientationAnchoredAdaptiveBannerAdSize` function is deprecated. Instead, use the `getLargeAnchoredAdaptiveBannerAdSize` function.
    * The `getAnchoredAdaptiveBannerAdSize` function is deprecated. Instead, use the `getLargeAnchoredAdaptiveBannerAdSizeWithOrientation` function.
* Updates GMA [Android](https://developers.google.com/admob/android/rel-notes) dependency to 25.1.0
* Updates GMA [iOS](https://developers.google.com/admob/ios/rel-notes) dependency to 13.2.0
* Uses latest UMP SDK:
  * [Android](https://developers.google.com/admob/android/privacy/release-notes) UMP SDK version 4.0.0.
  * [iOS](https://developers.google.com/admob/ios/privacy/download#release_notes) UMP SDK version 3.1.0.

## 7.0.0
* Added character limits expected for Native Ad Templates. Issues [1243](https://github.com/googleads/googleads-mobile-flutter/issues/1243) and [1332](https://github.com/googleads/googleads-mobile-flutter/issues/1332)
* Fixed padding for Native Ads small template. [Issue 1357](https://github.com/googleads/googleads-mobile-flutter/issues/1357)
* Updated to use Gradle plugin 9.2.1 [Issue 1361](https://github.com/googleads/googleads-mobile-flutter/issues/1361)
* Updates dependencies. [Issue 1366](https://github.com/googleads/googleads-mobile-flutter/issues/1366)
* Updates GMA [Android](https://developers.google.com/admob/android/rel-notes) dependency to 24.9.0
* Updates GMA [iOS](https://developers.google.com/admob/ios/rel-notes) dependency to 12.14.0
* Uses latest UMP SDK:
  * [Android](https://developers.google.com/admob/android/privacy/release-notes) UMP SDK version 4.0.0.
  * [iOS](https://developers.google.com/admob/ios/privacy/download#release_notes) UMP SDK version 3.1.0.

## 6.0.0
* Updates minimum Flutter SDK to 3.27.0
* Updates Dart SDK low bound to 3.6.0.
* Fixes AdMessageCodec deprecated API issue: https://github.com/googleads/googleads-mobile-flutter/issues/1242
* Adds a new API (`isMounted`) to support recycling ad banners
* Updates GMA [Android](https://developers.google.com/admob/android/rel-notes) dependency to 24.1.0
* Updates GMA [iOS](https://developers.google.com/admob/ios/rel-notes) dependency to 12.2.0
* Uses latest UMP SDK:
  * [Android](https://developers.google.com/admob/android/privacy/release-notes) UMP SDK version 3.2.0.
  * [iOS](https://developers.google.com/admob/ios/privacy/download#release_notes) UMP SDK version 3.0.0.

## 5.3.1
* Fixes dart SDK low bound building issues: https://github.com/googleads/googleads-mobile-flutter/issues/1234

## 5.3.0
* Updated WebView Flutter Android dependency 
* Adds support for the new Debug Geography enums for the UMP SDK: 
  * [Android](https://developers.google.com/admob/android/privacy/release-notes) UMP SDK version 3.1.0.
  * [iOS](https://developers.google.com/admob/ios/privacy/download#release_notes) UMP SDK version 2.7.0.
* Updates GMA [iOS](https://developers.google.com/admob/ios/rel-notes) dependency to 11.13.0
* Updates GMA [Android](https://developers.google.com/admob/android/rel-notes) dependency to 23.6.0

## 5.2.0
* Removed use of rootViewController for iOS GMA SDK which solved issues like 
  https://github.com/googleads/googleads-mobile-flutter/issues/1146 and https://github.com/googleads/googleads-mobile-flutter/issues/700.
* Android GMA SDK is now initialized on a background thread.
* Updates GMA [iOS](https://developers.google.com/admob/ios/rel-notes) dependency to 11.10.0
* Updates GMA [Android](https://developers.google.com/admob/android/rel-notes) dependency to 23.4.0

## 5.1.0
* Adds support for APIs from the [Android](https://developers.google.com/admob/android/privacy/release-notes) UMP SDK version 2.2.0.
* Adds support for APIs from the [iOS](https://developers.google.com/admob/ios/privacy/download#release_notes) UMP SDK version 2.4.0.

## 5.0.0
* Adds `MediationExtras` class to include parameters when using mediation through the implementation of `FlutterMediationExtras` in Android and `FlutterMediationExtras` in iOS.
* Deprecates `MediationNetworkExtrasProvider` and `FLTMediationNetworkExtrasProvider`.
* Removed the `orientation` parameter for the AppOpen Ad format.
* Bumps minimum Android SDK version to 21.
* Updates GMA iOS dependency to 11.2.0
* Updates GMA Android dependency to 23.0.0

## 4.0.0
* The minimum supported Flutter version is now 3.7.0.
* Removes `visibility_detector` as a dependency, and the workaround added in
  https://github.com/googleads/googleads-mobile-flutter/pull/610.
* Adds null checks for Ad Ids for Android in
  https://github.com/googleads/googleads-mobile-flutter/pull/967
* Updated Android dependencies in https://github.com/googleads/googleads-mobile-flutter/pull/843
* Updates GMA iOS dependency to 10.11.0
* Updates GMA Android dependency to 22.5.0

## 3.1.0
* Updates GMA iOS dependency to 10.9.0
* Adds explicit UMP SDK 2.1.0 dependency for Android.
* Fixes https://github.com/googleads/googleads-mobile-flutter/issues/735

## 3.0.0
* Adds support for `MobileAds.registerWebView()`. This API supports in-app ad monetization for
  `WebView`s. You can read more in the [android](https://developers.google.com/admob/android/webview)
  or [iOS](https://developers.google.com/admob/ios/webview) documentation.
  This plugin now depends on [webview_flutter](https://pub.dev/packages/webview_flutter), 
  [webview_flutter_wkwebview](https://pub.dev/packages/webview_flutter_wkwebview), and 
  [webview_flutter_android](https://pub.dev/packages/webview_flutter_android)
* Updates Android GMA dependency to 22.0.0 and iOS dependency to 10.4.0
* Fixes https://github.com/googleads/googleads-mobile-flutter/issues/700
* Updates minimum supported Xcode version to 14.1.

## 2.4.0
* Adds support for native templates, which are predefined layouts for native ads.
  * `NativeAd` has a new optional parameter, `nativeTemplateStyle` of type `NativeTemplateStyle`.
    If provided, the plugin will inflate and style a platform native ad view for you, instead of
    requiring you to write and register a NativeAdFactory (android) or FLTNativeAdFactory (iOS).
* Adds a new flag, AdWidget.optOutOfVisibilityDetectorWorkaround. Setting this to true
  lets you opt out of the fix added for https://github.com/googleads/googleads-mobile-flutter/issues/580,
  which was resolved in Flutter 3.7.0.

## 2.3.0
* Updates GMA iOS dependency to 9.13
* Updates GMA Android dependency to 21.3.0
* Updates request agent string based on metadata in AndroidManifest.xml or Info.plist

## 2.2.0
* Updates GMA iOS dependency to 9.11.0. This fixes dependency issues in apps that
  also depend on the latest version of Firebase: https://github.com/googleads/googleads-mobile-flutter/issues/673
* Adds the field `responseExtras` to `ResponseInfo`. See `ResponseInfo` docs:
  * https://developers.google.com/admob/flutter/response-info
  * https://developers.google.com/ad-manager/mobile-ads-sdk/flutter/response-info
* Fixes a crash introduced in 2.1.0, [issue #675](https://github.com/googleads/googleads-mobile-flutter/issues/675)

## 2.1.0
* Updates GMA dependencies to 21.2.0 (Android) and 9.10.0 (iOS):
* Adds `loadedAdapterResponseInfo` to `ResponseInfo` and the following fields to
  `AdapterResponseInfo`:
  * adSourceID
  * adSourceInstanceId
  * adSourceInstanceName
  * adSourceName
* Fixes [close button issue on iOS](https://github.com/googleads/googleads-mobile-flutter/issues/191)
## 2.0.1
* Bug fix for [issue 580](https://github.com/googleads/googleads-mobile-flutter/issues/580).
  Adds a workaround on Android to wait for the ad widget to become visible
  before attaching the platform view.

## 2.0.0
* Updates GMA Android dependency to 21.0.0 and iOS to 9.6.0
* Removes `credentials` from `AdapterResponseInfo`, which is replaced with
  `adUnitMapping`.
* Removes `serverSideVerificationOptions` from `RewardedAd.load()` and 
  `RewardedInterstitialAd.load()`, replacing them with setters 
  `RewardedAd.setServerSideVerificationOptions()` and 
  `RewardedInterstitialAd.setServerSideVerificationOptions()`. This lets you
  update the ssv after the ad is loaded.
* Removes static `testAdUnitId` parameters. See the
  [Admob](https://developers.google.com/admob/flutter/test-ads) and 
  [AdManager](https://developers.google.com/ad-manager/mobile-ads-sdk/flutter/test-ads)
  documentation for up to date test ad units.
* Removes `NativeAdListener.onNativeAdClicked`. You should use `onAdClicked`
  instead, which present on all ad listeners.
* Removes `AdRequest.location`

## 1.3.0
* Adds support for programmatically opening the debug options menu using`MobileAds.openDebugMenu(String adUnitId)`
* Adds support for Ad inspector APIs. See the [AdMob](https://developers.google.com/admob/flutter/ad-inspector)
  and [Ad Manager](https://developers.google.com/ad-manager/mobile-ads-sdk/flutter/ad-inspector)
  sites for integration guides.
* Adds support for User Messaging Platform. See the [AdMob](https://developers.google.com/admob/flutter/eu-consent)
  and [Ad Manager](https://developers.google.com/ad-manager/mobile-ads-sdk/flutter/eu-consent)
  sites for integration guides.

## 1.2.0
* Set new minimum height for `FluidAdWidget`.
  This is required after Flutter v2.11.0-0.1.pre because Android platform views
  that have no size don't load.
* Update GMA Android dependency to 20.6.0 and iOS to 8.13.0.
  * [Android release notes](https://developers.google.com/admob/android/rel-notes)
  * [iOS release notes](https://developers.google.com/admob/ios/rel-notes)
* Deprecate `AdapterResponseInfo.credentials` in favor of `adUnitMapping`
* Deprecates `LocationParams` in `AdRequest` and `AdManagerAdRequest`.

## 1.1.0
* Adds support for [Rewarded Interstitial](https://support.google.com/admob/answer/9884467) (beta) ad format.
* Adds support for `onAdClicked` events to all ad formats. `NativeAdListener.onNativeAdClicked` is now deprecated.
  * `FullScreenContentCallback` and `AdWithViewListeners` now have an `onAdClicked` event.
## 1.0.1

* Fix for [Issue 449](https://github.com/googleads/googleads-mobile-flutter/issues/449).
  In `LocationParams`, time is now treated as an optional parameter on Android.
* Fix for [Issue 447](https://github.com/googleads/googleads-mobile-flutter/issues/447),
  which affected mediation networks that require an Activity to be initialized on Android.

## 1.0.0

* Mediation is now supported in beta.
  * There are new APIs to support passing network extras to mediation adapters:
    * [MediationNetworkExtrasProvider](https://github.com/googleads/googleads-mobile-flutter/blob/master/packages/google_mobile_ads/android/src/main/java/io/flutter/plugins/googlemobileads/MediationNetworkExtrasProvider.java)
      on Android and [FLTMediationNetworkExtrasProvider](https://github.com/googleads/googleads-mobile-flutter/blob/master/packages/google_mobile_ads/ios/Classes/FLTConstants.h) on iOS
  * See the mediation example app [README](https://github.com/googleads/googleads-mobile-flutter/blob/master/packages/mediation_example/README.md)
    for more details on how to use these APIs.

* Fix for Android 12 issue [#330](https://github.com/googleads/googleads-mobile-flutter/issues/330)
  * This will break compilation on android if you do not already set `compileSdkVersion` to `31`, or override the WorkManager dependency to < 2.7.0:
      ```
      dependencies {
          implementation('androidx.work:work-runtime') {
              version {
                  strictly '2.6.0'
              }
          }
      }
      ```
* Fixes issue [#404](https://github.com/googleads/googleads-mobile-flutter/issues/404)
  * Adds a new dart class, `AppStateEventNotifier`. You should subscribe to `AppStateEventNotifier.appStateStream`
    instead of using `WidgetsBindingObserver` to listen to app foreground/background events.
  * See the app open [example app](https://github.com/googleads/googleads-mobile-flutter/tree/master/packages/app_open_example) for a reference
    on how to use the new API.

* Adds a new parameter `extras` to `AdRequest` and `AdManagerAdRequest`.
  * This can be used to pass additional signals to the AdMob adapter, such as
    [CCPA](https://developers.google.com/admob/android/ccpa) signals.
  * For example, to notify Google that [RDP](https://developers.google.com/admob/android/ccpa#rdp_signal)
    should be enabled when constructing an ad request:
    ```dart
      AdRequest request = AdRequest(extras: {'rdp': '1'});
    ```

## 0.13.6

* Partial fix for [#265](https://github.com/googleads/googleads-mobile-flutter/issues/265).
  * The partial fix allows you to load ads from a cached flutter engine in the add to app scenario,
    but it only works the first time the engine is attached to an activity.
  * Support for reusing the engine in another activity after the first one is destroyed is blocked
    by this Flutter issue which affects all platform views: https://github.com/flutter/flutter/issues/88880.
* Adds support for getRequestConfiguration API
  * [Android API reference](https://developers.google.com/android/reference/com/google/android/gms/ads/MobileAds#public-static-requestconfiguration-getrequestconfiguration)
  * [iOS API reference](https://developers.google.com/admob/ios/api/reference/Classes/GADMobileAds#requestconfiguration)
* Adds support for Fluid Ad Size (Ad Manager only)
  * Fluid ads dynamically adjust their height based on their width. To help display them we've added a new
    ad container, `FluidAdManagerBannerAd`, and a new widget `FluidAdWidget`.
  * You can see the [fluid_example.dart](https://github.com/googleads/googleads-mobile-flutter/blob/master/packages/google_mobile_ads/example/lib/fluid_example.dart) for a reference of how to load and display a fluid ad.
  * [Android API reference](https://developers.google.com/ad-manager/mobile-ads-sdk/android/native/styles#fluid_size)
  * [iOS API reference](https://developers.google.com/ad-manager/mobile-ads-sdk/ios/native/native-styles#fluid_size)
* Adds `AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize()` to support getting an `AnchoredAdaptiveBannerAdSize` in the current orientation.
  * Previously the user had to specify an orientation (portrait / landscape) to create an AnchoredAdaptiveBannerAdSize. It has been made optional with this version. SDK will determine the current orientation of the device and return an appropriate AdSize.
  * More information on anchored adaptive banners can be found here:
    * [Admob android](https://developers.google.com/admob/android/banner/anchored-adaptive)
    * [Admob iOS](https://developers.google.com/admob/ios/banner/anchored-adaptive)
    * [Ad manager android](https://developers.google.com/ad-manager/mobile-ads-sdk/android/banner/anchored-adaptive)
    * [Ad manager iOS](https://developers.google.com/ad-manager/mobile-ads-sdk/ios/banner/anchored-adaptive)
* Adds support for inline adaptive banner ads.
  * Inline adaptive banner ads are meant to be used in scrollable content. They are of variable height and can be as tall as the device screen.
    They differ from Fluid ads in that they only resize once when the ad is loaded.
    You can see the [inline_adaptive_example.dart](https://github.com/googleads/googleads-mobile-flutter/blob/master/packages/google_mobile_ads/example/lib/inline_adaptive_example.dart) for a reference of how to load and display
    inline adaptive banners.
  * More information on inline adaptive banners can be found here:
    * [Admob android](https://developers.google.com/admob/android/banner/inline-adaptive)
    * [Admob iOS](https://developers.google.com/admob/ios/banner/inline-adaptive)
    * [Ad manager android](https://developers.google.com/ad-manager/mobile-ads-sdk/android/banner/inline-adaptive)
    * [Ad manager iOS](https://developers.google.com/ad-manager/mobile-ads-sdk/ios/banner/inline-adaptive)
* Fix for [#369](https://github.com/googleads/googleads-mobile-flutter/issues/369)
  * Fixes setting the app volume in android (doesn't affect iOS).
* Adds support for setting location in `AdRequest` and `AdManagerAdRequest`.
  * Both `AdRequest` and `AdManagerAdRequest` have a new param, `location`.
  * Location data is not used to target Google Ads, but may be used by 3rd party ad networks.
  * See other packages for getting the location. For example, https://pub.dev/packages/location.
* Adds `publisherProvidedId` to `AdManagerAdRequest` to support [publisher provided ids](https://support.google.com/admanager/answer/2880055).

## 0.13.5

* Adds support for app open.
  * Implementation guidance can be found [here](https://developers.google.com/admob/flutter/app-open).
  * As a reference please also see the [example app](https://github.com/googleads/googleads-mobile-flutter/tree/master/packages/app_open_example).
  * Best practices can be found [here](https://support.google.com/admob/answer/9341964?hl=en).

## 0.13.4

* Adds support for muting and setting the volume level of the app.
* Visit the following links for more information:
  * https://developers.google.com/admob/android/global-settings#video_ad_volume_control
  * https://developers.google.com/android/reference/com/google/android/gms/ads/MobileAds#public-static-void-setappvolume-float-volume
* Adds support for setting immersive mode for Rewarded and Interstitial Ads in Android.
* Visit the following links for more information:
  * https://developers.google.com/android/reference/com/google/android/gms/ads/interstitial/InterstitialAd?hl=en#setImmersiveMode(boolean)
  * https://developers.google.com/android/reference/com/google/android/gms/ads/rewarded/RewardedAd#setImmersiveMode(boolean)
* Adds support for disableSDKCrashReporting in iOS; disableMediationInitialization and getVersionString in both the platforms.
  * https://developers.google.com/admob/ios/api/reference/Classes/GADMobileAds#-disablesdkcrashreporting
  * iOS (disableMediationInitialization): https://developers.google.com/admob/ios/api/reference/Classes/GADMobileAds#-disablemediationinitialization
  * Android (disableMediationAdapterInitialization): https://developers.google.com/android/reference/com/google/android/gms/ads/MobileAds#public-static-void-disablemediationadapterinitialization-context-context
  * https://developers.google.com/android/reference/com/google/android/gms/ads/MobileAds#getVersionString()

## 0.13.3

* Adds support for NativeAdOptions. More documentation also available for [Android](https://developers.google.com/admob/android/native/options) and [iOS](https://developers.google.com/admob/ios/native/options)

## 0.13.2+1

* Fixes [Issue #130](https://github.com/googleads/googleads-mobile-flutter/issues/130)

## 0.13.2

* Fixes a crash where [PlatformView.getView() returns null](https://github.com/googleads/googleads-mobile-flutter/issues/46)
* Fixes memory leaks on Android.
* Fixes a [crash on iOS](https://github.com/googleads/googleads-mobile-flutter/issues/138).
* Marks smart banner sizes as deprecated. Instead you should use adaptive banners.

## 0.13.1

* Adds support for the paid event callback.

## 0.13.0

* Updates GMA Android and iOS dependencies to 20.1.0 and 8.5.0, respectively.
* Renames APIs that use the `Publisher` prefix to `AdManager`.
* Rewarded and Interstitial ads now provide static `load` methods and a new `FullScreenContentCallback` for full screen events.
* Native ads use [GADNativeAdView](https://developers.google.com/ad-manager/mobile-ads-sdk/ios/api/reference/Classes/GADNativeAdView) for iOS
and [NativeAdView](https://developers.google.com/android/reference/com/google/android/gms/ads/nativead/NativeAdView) on Android.
* Adds support for [ResponseInfo](https://developers.google.com/admob/android/response-info).
* Adds support for [same app key](https://developers.google.com/admob/ios/ios14#same_app_key) on iOS.
* Removes `testDevices` from `AdRequest`. Use `MobileAds.updateRequestConfiguration` to set test device ids.
* Removes `Ad.isLoaded()`. Instead you should use the `onAdLoaded` callback to track whether an ad is loaded.
* Removes need to call `Ad.dispose()` for Rewarded and Interstitial ads when they fail to load.

## 0.12.2+1

* Fix anchored adaptive banner message corruption error.
* Update example app with better practices and adaptive banner.

## 0.12.2

* Add support for anchored adaptive banners.

## 0.12.1+1

* Fixes a [crash with Swift based native ads](https://github.com/googleads/googleads-mobile-flutter/issues/121)

## 0.12.1

* Rewarded ads now take an optional `ServerSideVerification`, to support [custom data in rewarded ads](https://developers.google.com/admob/ios/rewarded-video-ssv#custom_data).

## 0.12.0

* Migrated to null safety. Minimum Dart SDK version is bumped to 2.12.0.

## 0.11.0+4

* Fixes a [bug](https://github.com/googleads/googleads-mobile-flutter/issues/47) where state is not properly cleaned up on hot restart.
* Update README and example app to appropriately dispose ads.

## 0.11.0+3

* Fixes an [Android crash](https://github.com/googleads/googleads-mobile-flutter/issues/46) when reusing Native and Banner Ad objects.
* Fixes [iOS memory leaks](https://github.com/googleads/googleads-mobile-flutter/issues/69).
* Adds a section on Ad Manager to the README.
* Updates iOS setup in the README to include SKAdNetwork.

## 0.11.0+2

* Set min Android version to `19`.
* Fixes bug that displayed "This AdWidget is already in the Widget tree".
* Update minimum gradle version.
* Add references to the [codelab](https://codelabs.developers.google.com/codelabs/admob-inline-ads-in-flutter#0) in the README.

## 0.11.0+1

* Improve AdRequest documentation and fix README heading.

## 0.11.0
Open beta release of the Google Mobile Ads Flutter plugin.
Please see the [README](https://github.com/googleads/googleads-mobile-flutter/blob/master/README.md) for updated integration steps.

* Package and file names have been renamed from `firebase_admob` to `google_mobile_ads`.

* Removes support for legacy plugin APIs.

* Removes Firebase dependencies.

* Adds support for `RequestConfiguration` targeting APIs.

* Adds support for Ad Manager key values, via the new `Publisher` ad containers.
See `PublisherBannerAd` and similar classes.

* Shows warning if an `Ad` object is reused without being disposed.

* Removes support for V1 embedding.

* Add version to request agent.

## 0.10.0

* Old Plugin API has been moved to `lib/firebase_admob_legacy.dart`. To keep using the old API change
`import 'package:firebase_admob/firebase_admob.dart';` to
`import 'package:firebase_admob/firebase_admob_legacy.dart';`.

* Updated `RewardedAd` to the latest API. Instantiating and displaying a `RewardedAd` is now similar
to`InterstitialAd`. See README for more info. A simple example is shown below.
```dart
final RewardedAd myRewardedAd = RewardedAd(
  adUnitId: RewardedAd.testAdUnitId,
  request: AdRequest(),
  listener: AdListener(
    onAdLoaded: (Ad ad) => (ad as RewardedAd).show(),
  ),
);
myRewardedAd.load();
```

* Replacement of `MobileAdEvent` callbacks with improved `AdListener`.
```dart
BannerAd(
 listener: (MobileAdEvent event) {
   print("BannerAd event $event");
 },
);
```

can be replaced by:

```dart
BannerAd(
  listener: AdListener(
    onAdLoaded: (Ad ad) => print('$BannerAd loaded.'),
    onAdFailedToLoad: (Ad ad) => print('$BannerAd failed to load.'),
  ),
);
```

* `MobileAdTargeting` has been renamed to `AdRequest` to keep consistent with SDK.
* `MobileAd` has been renamed to `Ad`.

* Fix smart banners on iOS.
  - `AdSize.smartBanner` is for Android only.
  - `AdSize.smartBannerPortrait` and `AdSize.smartBannerLandscape` are only for iOS.
  - Use `Adsize.getSmartBanner(Orientation)` to get the correct value depending on platform. The
  orientation can be retrieved using a `BuildContext`:
```dart
Orientation currentOrientation = MediaQuery.of(context).orientation;
```

* Removal of `show()` for `BannerAd` and `NativeAd` since they can now be displayed within a widget
tree.
* Showing of `InterstitialAd` and `RewardedAd` should now wait for `AdListener.onAdLoaded` callback
before calling `show()` as best practice:

```dart
InterstitialAd(
  adUnitId: InterstitialAd.testAdUnitId,
  targetingInfo: targetingInfo,
  listener: (MobileAdEvent event) {
    print("InterstitialAd event $event");
  },
)
  ..load()
  ..show();
```

can be replaced by:

```dart
final InterstatialAd interstitial = InterstatialAd(
  adUnitId: InterstatialAd.testAdUnitId,
  request: AdRequest(),
  listener: AdListener(
    onAdLoaded: (Ad ad) => (ad as InterstatialAd).show(),
  ),
)..load();
```

* `Ad.load()` no longer returns a boolean that only confirms the method was called successfully.

## 0.9.3+4

* Bump Dart version requirement.

## 0.9.3+3

* Provide a default `MobileAdTargetingInfo` for `RewardedVideoAd.load()`. `RewardedVideoAd.load()`
would inadvertently cause a crash if `MobileAdTargetingInfo` was excluded.

## 0.9.3+2

* Fixed bug related to simultaneous ad loading behavior on iOS.

## 0.9.3+1

* Modified README to reflect supporting Native Ads.

## 0.9.3

* Support Native Ads on iOS.

## 0.9.2+1

* Added note about required Google Service config files.

## 0.9.2

* Add basic Native Ads support for Android.

## 0.9.1+3

* Replace deprecated `getFlutterEngine` call on Android.

## 0.9.1+2

* Make the pedantic dev_dependency explicit.

## 0.9.1+1

* Enable custom parameters for rewarded video server-side verification callbacks.

## 0.9.1

* Support v2 embedding. This will remain compatible with the original embedding and won't require
  app migration.

## 0.9.0+10

* Remove the deprecated `author:` field from pubspec.yaml
* Migrate the plugin to the pubspec platforms manifest.
* Bump the minimum Flutter version to 1.10.0.

## 0.9.0+9

* Updated README instructions for contributing for consistency with other Flutterfire plugins.

## 0.9.0+8

* Remove AndroidX warning.

## 0.9.0+7

* Update Android gradle plugin, gradle, and Admob versions.
* Improvements to the Android implementation, fixing warnings about a possible null pointer exception.
* Fixed an issue where an advertisement could incorrectly remain displayed when transitioning to another screen.

## 0.9.0+6

* Remove duplicate example from documentation.

## 0.9.0+5

* Update documentation to reflect new repository location.

## 0.9.0+4

* Add the ability to horizontally adjust the ads banner location by specifying a pixel offset from the centre.

## 0.9.0+3

* Update google-services Android gradle plugin to 4.3.0 in documentation and examples.

## 0.9.0+2

* On Android, no longer crashes when registering the plugin if no activity is available.

## 0.9.0+1

* Add missing template type parameter to `invokeMethod` calls.
* Bump minimum Flutter version to 1.5.0.

## 0.9.0

* Update Android dependencies to latest.

## 0.8.0+4

* Update documentation to add AdMob App ID in Info.plist
* Add iOS AdMob App ID in Info.plist in example project

## 0.8.0+3

* Log messages about automatic configuration of the default app are now less confusing.

## 0.8.0+2

* Remove categories.

## 0.8.0+1

* Log a more detailed warning at build time about the previous AndroidX
  migration.

## 0.8.0

* **Breaking change**. Migrate from the deprecated original Android Support
  Library to AndroidX. This shouldn't result in any functional changes, but it
  requires any Android apps using this plugin to [also
  migrate](https://developer.android.com/jetpack/androidx/migrate) if they're
  using the original support library.

## 0.7.0

* Mark Dart code as deprecated where the newer version AdMob deprecates features (Birthday, Gender, and Family targeting).
* Update gradle dependencies.
* Add documentation for new AndroidManifest requirements.

## 0.6.1+1

* Bump Android dependencies to latest.
* __THIS WAS AN UNINTENTIONAL BREAKING CHANGE__. Users should consume 0.6.1 instead if they need the old API, or 0.7.0 for the bumped version.
* Guide how to fix crash with admob version 17.0.0 in README

## 0.6.1

* listener on MobileAd shouldn't be final.
* Ad listeners can to be set in or out of Ad initialization.

## 0.6.0

* Add nonPersonalizedAds option to MobileAdTargetingInfo

## 0.5.7

* Bumped mockito dependency to pick up Dart 2 support.

## 0.5.6

* Bump Android and Firebase dependency versions.

## 0.5.5

* Updated Gradle tooling to match Android Studio 3.1.2.

## 0.5.4+1

* Graduate to beta.

## 0.5.4

* Fixed a bug that was causing rewarded video failure event to be called on the wrong listener.

## 0.5.3

* Updated Google Play Services dependencies to version 15.0.0.
* Added handling of rewarded video completion event.

## 0.5.2

* Simplified podspec for Cocoapods 1.5.0, avoiding link issues in app archives.

## 0.5.1

* Fixed Dart 2 type errors.

## 0.5.0

* **Breaking change**. The BannerAd constructor now requires an AdSize
  parameter. BannerAds can be created with AdSize.smartBanner, or one of
  the other predefined AdSize values. Previously BannerAds were always
  defined with the smartBanner size.

## 0.4.0

* **Breaking change**. Set SDK constraints to match the Flutter beta release.

## 0.3.2

* Fixed Dart 2 type errors.

## 0.3.1

* Enabled use in Swift projects.

## 0.3.0

* Added support for rewarded video ads.
* **Breaking change**. The properties and parameters named "unitId" in BannerAd
  and InterstitialAd have been renamed to "adUnitId" to better match AdMob's
  documentation and UI.

## 0.2.3

* Simplified and upgraded Android project template to Android SDK 27.
* Updated package description.

## 0.2.2

* Added platform-specific App IDs and ad unit IDs to example.
* Separated load and show functionality for interstitials in example.

## 0.2.1

* Use safe area layout to place ad in iOS 11

## 0.2.0

* **Breaking change**. MobileAd TargetingInfo requestAgent is now hardcoded to 'flutter-alpha'.

## 0.1.0

* **Breaking change**. Upgraded to Gradle 4.1 and Android Studio Gradle plugin
  3.0.1. Older Flutter projects need to upgrade their Gradle setup as well in
  order to use this version of the plugin. Instructions can be found
  [here](https://github.com/flutter/flutter/wiki/Updating-Flutter-projects-to-Gradle-4.1-and-Android-Studio-Gradle-plugin-3.0.1).
* Relaxed GMS dependency to [11.4.0,12.0[

## 0.0.3

* Add FLT prefix to iOS types
* Change GMS dependency to 11.4.+

## 0.0.2

* Change GMS dependency to 11.+

## 0.0.1

* Initial Release: not ready for production use
