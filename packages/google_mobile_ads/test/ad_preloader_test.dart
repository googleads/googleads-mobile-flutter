// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
// https://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

import 'package:flutter/services.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:google_mobile_ads/google_mobile_ads.dart';
import 'package:google_mobile_ads/src/ad_instance_manager.dart';

Future<void> _sendPreloadEvent(
  String preloadId,
  String eventName, [
  Map<String, dynamic>? additionalArgs,
]) async {
  final Map<String, dynamic> args = <String, dynamic>{
    'preloadId': preloadId,
    'eventName': eventName,
    ...?additionalArgs,
  };
  final ByteData data = instanceManager.channel.codec.encodeMethodCall(
    MethodCall('onPreloadEvent', args),
  );
  await TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
      .handlePlatformMessage('plugins.flutter.io/google_mobile_ads', data, (_) {
        // No reply expected.
      });
}

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  group('Ad Preloader isolation and edge-case tests', () {
    final List<MethodCall> log = <MethodCall>[];
    Object? Function(MethodCall call)? methodResultOverride;

    setUp(() {
      log.clear();
      methodResultOverride = null;
      instanceManager = AdInstanceManager(
        'plugins.flutter.io/google_mobile_ads',
      );
      TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
          .setMockMethodCallHandler(instanceManager.channel, (
            MethodCall methodCall,
          ) async {
            log.add(methodCall);
            if (methodResultOverride != null) {
              return methodResultOverride!(methodCall);
            }
            return null;
          });
    });

    tearDown(() async {
      methodResultOverride = null;
      await InterstitialAdPreloader.destroyAll();
      await RewardedAdPreloader.destroyAll();
      await AppOpenAdPreloader.destroyAll();
      TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
          .setMockMethodCallHandler(instanceManager.channel, null);
    });

    test(
      'destroyAll unregisters only callbacks and factories for its format',
      () async {
        final List<String> exhaustedIds = <String>[];

        await InterstitialAdPreloader.start(
          preloadId: 'interstitial-1',
          preloadConfiguration: const PreloadConfiguration(
            adUnitId: 'interstitial-unit-1',
          ),
          callback: PreloadCallback(onAdsExhausted: exhaustedIds.add),
        );
        await InterstitialAdPreloader.start(
          preloadId: 'interstitial-2',
          preloadConfiguration: const PreloadConfiguration(
            adUnitId: 'interstitial-unit-2',
          ),
          callback: PreloadCallback(onAdsExhausted: exhaustedIds.add),
        );
        await RewardedAdPreloader.start(
          preloadId: 'rewarded-1',
          preloadConfiguration: const PreloadConfiguration(
            adUnitId: 'rewarded-unit-1',
          ),
          callback: PreloadCallback(onAdsExhausted: exhaustedIds.add),
        );
        await AppOpenAdPreloader.start(
          preloadId: 'app-open-1',
          preloadConfiguration: const PreloadConfiguration(
            adUnitId: 'app-open-unit-1',
          ),
          callback: PreloadCallback(onAdsExhausted: exhaustedIds.add),
        );

        log.clear();
        await InterstitialAdPreloader.destroyAll();

        expect(log, <Matcher>[
          isMethodCall(
            'MobileAds#destroyAllPreloaders',
            arguments: <String, dynamic>{'className': 'InterstitialAd'},
          ),
        ]);

        await _sendPreloadEvent('interstitial-1', 'onAdsExhausted');
        await _sendPreloadEvent('interstitial-2', 'onAdsExhausted');
        await _sendPreloadEvent('rewarded-1', 'onAdsExhausted');
        await _sendPreloadEvent('app-open-1', 'onAdsExhausted');

        expect(exhaustedIds, <String>['rewarded-1', 'app-open-1']);

        // Verify _preloadedAds factory state: destroyed format falls back to
        // the platform-provided adUnitId while surviving formats keep their
        // registered PreloadConfiguration.
        methodResultOverride = (MethodCall call) {
          if (call.method == 'MobileAds#pollAd') {
            return <String, dynamic>{'adUnitId': 'fallback-unit'};
          }
          return null;
        };
        final InterstitialAd? polledInterstitial =
            await InterstitialAdPreloader.pollAd('interstitial-1');
        final RewardedAd? polledRewarded = await RewardedAdPreloader.pollAd(
          'rewarded-1',
        );
        expect(polledInterstitial?.adUnitId, 'fallback-unit');
        expect(polledRewarded?.adUnitId, 'rewarded-unit-1');
      },
    );

    test(
      'destroy unregisters only the matching preloadId for the same format',
      () async {
        final List<String> exhaustedIds = <String>[];

        await RewardedAdPreloader.start(
          preloadId: 'rewarded-1',
          preloadConfiguration: const PreloadConfiguration(adUnitId: 'unit-1'),
          callback: PreloadCallback(onAdsExhausted: exhaustedIds.add),
        );
        await RewardedAdPreloader.start(
          preloadId: 'rewarded-2',
          preloadConfiguration: const PreloadConfiguration(adUnitId: 'unit-2'),
          callback: PreloadCallback(onAdsExhausted: exhaustedIds.add),
        );

        log.clear();
        await RewardedAdPreloader.destroy('rewarded-1');

        expect(log, <Matcher>[
          isMethodCall(
            'MobileAds#destroyPreloader',
            arguments: <String, dynamic>{
              'preloadId': 'rewarded-1',
              'className': 'RewardedAd',
            },
          ),
        ]);

        await _sendPreloadEvent('rewarded-1', 'onAdsExhausted');
        await _sendPreloadEvent('rewarded-2', 'onAdsExhausted');

        expect(exhaustedIds, <String>['rewarded-2']);
      },
    );

    test(
      'destroy ignores a preloadId registered under a different format',
      () async {
        final List<String> exhaustedIds = <String>[];

        await RewardedAdPreloader.start(
          preloadId: 'rewarded-1',
          preloadConfiguration: const PreloadConfiguration(
            adUnitId: 'rewarded-unit-1',
          ),
          callback: PreloadCallback(onAdsExhausted: exhaustedIds.add),
        );

        log.clear();
        await InterstitialAdPreloader.destroy('rewarded-1');

        expect(log, <Matcher>[
          isMethodCall(
            'MobileAds#destroyPreloader',
            arguments: <String, dynamic>{
              'preloadId': 'rewarded-1',
              'className': 'InterstitialAd',
            },
          ),
        ]);

        await _sendPreloadEvent('rewarded-1', 'onAdsExhausted');
        expect(exhaustedIds, <String>['rewarded-1']);

        methodResultOverride = (MethodCall call) {
          if (call.method == 'MobileAds#pollAd') {
            return <String, dynamic>{'adUnitId': 'fallback-unit'};
          }
          return null;
        };
        final RewardedAd? polledRewarded = await RewardedAdPreloader.pollAd(
          'rewarded-1',
        );
        expect(polledRewarded?.adUnitId, 'rewarded-unit-1');
      },
    );

    test('pollAd tracks returned ad with allocated adId', () async {
      const ResponseInfo responseInfo = ResponseInfo(
        responseId: 'polled-resp',
        responseExtras: <String, dynamic>{},
      );
      await AppOpenAdPreloader.start(
        preloadId: 'app-open-1',
        preloadConfiguration: const PreloadConfiguration(
          adUnitId: 'app-open-unit',
        ),
        callback: const PreloadCallback(),
      );
      log.clear();

      methodResultOverride = (MethodCall call) {
        if (call.method == 'MobileAds#pollAd') {
          return <String, dynamic>{
            'adUnitId': 'app-open-unit',
            'responseInfo': responseInfo,
          };
        }
        return null;
      };

      final AppOpenAd? ad = await AppOpenAdPreloader.pollAd('app-open-1');
      expect(ad, isNotNull);
      expect(ad!.adUnitId, 'app-open-unit');
      expect(ad.responseInfo?.responseId, 'polled-resp');
      expect(instanceManager.adIdFor(ad), 0);
      expect(instanceManager.adFor(0), ad);
      expect(log, <Matcher>[
        isMethodCall(
          'MobileAds#pollAd',
          arguments: <String, dynamic>{
            'preloadId': 'app-open-1',
            'className': 'AppOpenAd',
            'adId': 0,
          },
        ),
      ]);
    });

    test('pollAd returns null and tracks nothing when empty', () async {
      methodResultOverride = (_) => null;

      final AppOpenAd? emptyAd = await AppOpenAdPreloader.pollAd('app-open-1');
      expect(emptyAd, isNull);
      expect(instanceManager.adFor(0), isNull);
      expect(log, <Matcher>[
        isMethodCall(
          'MobileAds#pollAd',
          arguments: <String, dynamic>{
            'preloadId': 'app-open-1',
            'className': 'AppOpenAd',
            'adId': 0,
          },
        ),
      ]);
    });

    test(
      'query methods return safe defaults on null platform responses',
      () async {
        methodResultOverride = (_) => null;

        expect(await InterstitialAdPreloader.isAdAvailable('p1'), isFalse);
        expect(await InterstitialAdPreloader.getNumAdsAvailable('p1'), 0);
        expect(await InterstitialAdPreloader.getConfiguration('p1'), isNull);
        expect(await InterstitialAdPreloader.getConfigurations(), isEmpty);

        expect(log, <Matcher>[
          isMethodCall(
            'MobileAds#isPreloadedAdAvailable',
            arguments: <String, dynamic>{
              'preloadId': 'p1',
              'className': 'InterstitialAd',
            },
          ),
          isMethodCall(
            'MobileAds#getNumAdsAvailable',
            arguments: <String, dynamic>{
              'preloadId': 'p1',
              'className': 'InterstitialAd',
            },
          ),
          isMethodCall(
            'MobileAds#getPreloadConfiguration',
            arguments: <String, dynamic>{
              'preloadId': 'p1',
              'className': 'InterstitialAd',
            },
          ),
          isMethodCall(
            'MobileAds#getPreloadConfigurations',
            arguments: <String, dynamic>{'className': 'InterstitialAd'},
          ),
        ]);
      },
    );
  });
}
