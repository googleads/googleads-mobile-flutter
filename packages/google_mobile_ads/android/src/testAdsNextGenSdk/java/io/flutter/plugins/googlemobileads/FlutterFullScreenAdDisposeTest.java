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

package io.flutter.plugins.googlemobileads;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAd;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAd;
import com.google.android.libraries.ads.mobile.sdk.rewardedinterstitial.RewardedInterstitialAd;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

@RunWith(RobolectricTestRunner.class)
public class FlutterFullScreenAdDisposeTest {

  private AdInstanceManager mockManager;
  private FlutterAdRequest request;
  private FlutterAdLoader mockLoader;

  @Before
  public void setUp() {
    mockManager = mock(AdInstanceManager.class);
    request = new FlutterAdRequest.Builder().build();
    mockLoader = mock(FlutterAdLoader.class);
  }

  @Test
  public void interstitialAd_disposeAndLateLoad_destroysAd() {
    InterstitialAd loaded = mock(InterstitialAd.class);
    when(loaded.getResponseInfo()).thenReturn(mock(ResponseInfo.class));
    FlutterInterstitialAd ad =
        new FlutterInterstitialAd(1, mockManager, "test-ad-unit", request, mockLoader);

    ad.onAdLoaded(loaded);
    ad.dispose();
    ad.dispose();
    verify(loaded).destroy();

    InterstitialAd lateLoaded = mock(InterstitialAd.class);
    ad.onAdLoaded(lateLoaded);
    verify(lateLoaded).destroy();
    verify(mockManager).onAdLoaded(1, loaded.getResponseInfo());
    verifyNoMoreInteractions(mockManager);
  }

  @Test
  public void appOpenAd_disposeAndLateLoad_destroysAd() {
    AppOpenAd loaded = mock(AppOpenAd.class);
    when(loaded.getResponseInfo()).thenReturn(mock(ResponseInfo.class));
    FlutterAppOpenAd ad =
        new FlutterAppOpenAd(2, mockManager, "test-ad-unit", request, null, mockLoader);

    ad.onAdLoaded(loaded);
    ad.dispose();
    verify(loaded).destroy();

    AppOpenAd lateLoaded = mock(AppOpenAd.class);
    ad.onAdLoaded(lateLoaded);
    verify(lateLoaded).destroy();
    verify(mockManager).onAdLoaded(2, loaded.getResponseInfo());
    verifyNoMoreInteractions(mockManager);
  }

  @Test
  public void rewardedAd_disposeAndLateLoad_destroysAd() {
    RewardedAd loaded = mock(RewardedAd.class);
    when(loaded.getResponseInfo()).thenReturn(mock(ResponseInfo.class));
    FlutterRewardedAd ad =
        new FlutterRewardedAd(3, mockManager, "test-ad-unit", request, mockLoader);

    ad.onAdLoaded(loaded);
    ad.dispose();
    verify(loaded).destroy();

    RewardedAd lateLoaded = mock(RewardedAd.class);
    ad.onAdLoaded(lateLoaded);
    verify(lateLoaded).destroy();
    verify(mockManager).onAdLoaded(3, loaded.getResponseInfo());
    verifyNoMoreInteractions(mockManager);
  }

  @Test
  public void rewardedInterstitialAd_disposeAndLateLoad_destroysAd() {
    RewardedInterstitialAd loaded = mock(RewardedInterstitialAd.class);
    when(loaded.getResponseInfo()).thenReturn(mock(ResponseInfo.class));
    FlutterRewardedInterstitialAd ad =
        new FlutterRewardedInterstitialAd(4, mockManager, "test-ad-unit", request, mockLoader);

    ad.onAdLoaded(loaded);
    ad.dispose();
    verify(loaded).destroy();

    RewardedInterstitialAd lateLoaded = mock(RewardedInterstitialAd.class);
    ad.onAdLoaded(lateLoaded);
    verify(lateLoaded).destroy();
    verify(mockManager).onAdLoaded(4, loaded.getResponseInfo());
    verifyNoMoreInteractions(mockManager);
  }
}
