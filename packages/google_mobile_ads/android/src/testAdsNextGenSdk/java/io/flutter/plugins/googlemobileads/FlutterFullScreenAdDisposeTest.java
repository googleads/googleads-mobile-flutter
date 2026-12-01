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
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import android.app.Activity;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAd;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback;
import org.mockito.ArgumentCaptor;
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

  @Test
  public void interstitialAd_disposeWhileShowing_destroysOnlyAfterDismissed() {
    when(mockManager.getActivity()).thenReturn(mock(Activity.class));
    InterstitialAd loaded = mock(InterstitialAd.class);
    FlutterInterstitialAd ad =
        new FlutterInterstitialAd(5, mockManager, "test-ad-unit", request, mockLoader);
    ad.onAdLoaded(loaded);

    ad.show();
    ArgumentCaptor<InterstitialAdEventCallback> callback =
        ArgumentCaptor.forClass(InterstitialAdEventCallback.class);
    verify(loaded).setAdEventCallback(callback.capture());

    ad.dispose();
    verify(loaded, never()).destroy();

    callback.getValue().onAdDismissedFullScreenContent();
    verify(loaded).destroy();
  }

  @Test
  public void rewardedAd_disposeWhileShowing_destroysOnlyAfterShowFailed() {
    when(mockManager.getActivity()).thenReturn(mock(Activity.class));
    RewardedAd loaded = mock(RewardedAd.class);
    FlutterRewardedAd ad =
        new FlutterRewardedAd(6, mockManager, "test-ad-unit", request, mockLoader);
    ad.onAdLoaded(loaded);

    ad.show();
    ArgumentCaptor<RewardedAdEventCallback> callback =
        ArgumentCaptor.forClass(RewardedAdEventCallback.class);
    verify(loaded).setAdEventCallback(callback.capture());

    ad.dispose();
    verify(loaded, never()).destroy();

    callback
        .getValue()
        .onAdFailedToShowFullScreenContent(
            new FullScreenContentError(
                FullScreenContentError.ErrorCode.MEDIATION_SHOW_ERROR, "failed", null));
    verify(loaded).destroy();
  }

  @Test
  public void rewardedAd_dismissedThenDisposed_destroysOnDispose() {
    when(mockManager.getActivity()).thenReturn(mock(Activity.class));
    RewardedAd loaded = mock(RewardedAd.class);
    FlutterRewardedAd ad =
        new FlutterRewardedAd(7, mockManager, "test-ad-unit", request, mockLoader);
    ad.onAdLoaded(loaded);

    ad.show();
    ArgumentCaptor<RewardedAdEventCallback> callback =
        ArgumentCaptor.forClass(RewardedAdEventCallback.class);
    verify(loaded).setAdEventCallback(callback.capture());
    callback.getValue().onAdDismissedFullScreenContent();
    verify(loaded, never()).destroy();

    ad.dispose();
    verify(loaded).destroy();
  }
}
