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

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import android.content.Context;
import android.os.Looper;
import androidx.test.core.app.ApplicationProvider;
import com.google.android.ads.nativetemplates.TemplateView;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdLoader;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdLoaderCallback;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.googlemobileads.nativetemplates.FlutterNativeTemplateStyle;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.Shadows;

@RunWith(RobolectricTestRunner.class)
public class FlutterNativeAdTest {

  private Context context;
  private AdInstanceManager manager;
  private MockedStatic<NativeAdLoader> mockedNativeAdLoader;

  @Before
  public void setup() {
    context = ApplicationProvider.getApplicationContext();
    manager = new AdInstanceManager(mock(MethodChannel.class));
    mockedNativeAdLoader = Mockito.mockStatic(NativeAdLoader.class);
  }

  @After
  public void tearDown() {
    mockedNativeAdLoader.close();
  }

  @Test
  public void load_withAdRequest_setsRequestAgent() {
    FlutterNativeAd nativeAd =
        new FlutterNativeAd.Builder(context)
            .setId(1)
            .setManager(manager)
            .setAdUnitId("test-ad-unit")
            .setAdFactory(mock(NativeAdFactory.class))
            .setRequest(
                new FlutterAdRequest.Builder()
                    .setRequestAgent(Constants.REQUEST_AGENT_PREFIX_VERSIONED)
                    .build())
            .setFlutterAdLoader(new FlutterAdLoader(context))
            .build();

    nativeAd.load();

    ArgumentCaptor<NativeAdRequest> captor = ArgumentCaptor.forClass(NativeAdRequest.class);
    mockedNativeAdLoader.verify(
        () -> NativeAdLoader.load(captor.capture(), any(NativeAdLoaderCallback.class)));
    assertEquals(Constants.REQUEST_AGENT_PREFIX_VERSIONED, captor.getValue().getRequestAgent());
  }

  @Test
  public void load_withAdManagerAdRequest_setsRequestAgent() {
    FlutterNativeAd nativeAd =
        new FlutterNativeAd.Builder(context)
            .setId(2)
            .setManager(manager)
            .setAdUnitId("test-ad-unit")
            .setAdFactory(mock(NativeAdFactory.class))
            .setAdManagerRequest(
                (FlutterAdManagerAdRequest)
                    new FlutterAdManagerAdRequest.Builder()
                        .setRequestAgent(Constants.REQUEST_AGENT_PREFIX_VERSIONED)
                        .build())
            .setFlutterAdLoader(new FlutterAdLoader(context))
            .build();

    nativeAd.load();

    ArgumentCaptor<NativeAdRequest> captor = ArgumentCaptor.forClass(NativeAdRequest.class);
    mockedNativeAdLoader.verify(
        () -> NativeAdLoader.load(captor.capture(), any(NativeAdLoaderCallback.class)));
    assertEquals(Constants.REQUEST_AGENT_PREFIX_VERSIONED, captor.getValue().getRequestAgent());
  }

  @Test
  public void dispose_afterLoaded_destroysViewAndNativeAd() {
    NativeAdFactory mockFactory = mock(NativeAdFactory.class);
    NativeAdView mockView = mock(NativeAdView.class);
    NativeAd mockNativeAd = mock(NativeAd.class);
    when(mockNativeAd.getResponseInfo()).thenReturn(mock(ResponseInfo.class));
    when(mockFactory.createNativeAd(mockNativeAd, null)).thenReturn(mockView);

    FlutterNativeAd nativeAd =
        new FlutterNativeAd.Builder(context)
            .setId(3)
            .setManager(manager)
            .setAdUnitId("test-ad-unit")
            .setAdFactory(mockFactory)
            .setRequest(new FlutterAdRequest.Builder().build())
            .setFlutterAdLoader(new FlutterAdLoader(context))
            .build();

    nativeAd.onNativeAdLoaded(mockNativeAd);
    nativeAd.dispose();
    nativeAd.dispose();

    verify(mockView).destroy();
    verify(mockNativeAd).destroy();
  }

  @Test
  public void dispose_withTemplateView_destroysNativeAdExactlyOnce() {
    FlutterNativeTemplateStyle mockStyle = mock(FlutterNativeTemplateStyle.class);
    TemplateView mockTemplateView = mock(TemplateView.class);
    NativeAd mockNativeAd = mock(NativeAd.class);
    when(mockNativeAd.getResponseInfo()).thenReturn(mock(ResponseInfo.class));
    when(mockStyle.asTemplateView(context)).thenReturn(mockTemplateView);

    FlutterNativeAd nativeAd =
        new FlutterNativeAd.Builder(context)
            .setId(5)
            .setManager(manager)
            .setAdUnitId("test-ad-unit")
            .setNativeTemplateStyle(mockStyle)
            .setRequest(new FlutterAdRequest.Builder().build())
            .setFlutterAdLoader(new FlutterAdLoader(context))
            .build();

    nativeAd.onNativeAdLoaded(mockNativeAd);
    nativeAd.dispose();

    nativeAd.dispose();

    verify(mockTemplateView, never()).destroyNativeAd();
    verify(mockNativeAd).destroy();
  }

  @Test
  public void onNativeAdLoaded_afterDispose_destroysNativeAdWithoutCreatingView() {
    AdInstanceManager mockManager = mock(AdInstanceManager.class);
    NativeAdFactory mockFactory = mock(NativeAdFactory.class);
    NativeAd mockNativeAd = mock(NativeAd.class);

    FlutterNativeAd nativeAd =
        new FlutterNativeAd.Builder(context)
            .setId(4)
            .setManager(mockManager)
            .setAdUnitId("test-ad-unit")
            .setAdFactory(mockFactory)
            .setRequest(new FlutterAdRequest.Builder().build())
            .setFlutterAdLoader(new FlutterAdLoader(context))
            .build();

    nativeAd.dispose();
    nativeAd.onNativeAdLoaded(mockNativeAd);

    verify(mockNativeAd).destroy();
    verify(mockFactory, never()).createNativeAd(any(), any());
    verify(mockManager, never()).onAdLoaded(any(Integer.class), any());
  }

  @Test
  public void loadedListener_whenDelegateNull_destroysNativeAd() {
    NativeAd mockNativeAd = mock(NativeAd.class);
    AdHolder<NativeAd> disposedHolder = new AdHolder<>();
    disposedHolder.dispose();
    FlutterNativeAdLoadedListener listener =
        new FlutterNativeAdLoadedListener(null, disposedHolder);

    listener.onNativeAdLoaded(mockNativeAd);
    Shadows.shadowOf(Looper.getMainLooper()).idle();

    verify(mockNativeAd).destroy();
  }
}
