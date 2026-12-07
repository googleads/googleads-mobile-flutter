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
import static org.junit.Assert.assertFalse;
import static org.mockito.Mockito.mock;

import android.content.Context;
import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.AdSourceResponseInfo;
import io.flutter.plugins.googlemobileads.FlutterAd.FlutterAdapterResponseInfo;
import io.flutter.plugins.googlemobileads.FlutterAdSize.AdSizeFactory;
import java.nio.ByteBuffer;
import java.util.Map;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

/** Tests for Next-Gen SDK {@link FlutterAdapterResponseInfo}. */
@RunWith(RobolectricTestRunner.class)
public class FlutterResponseInfoTest {

  @Test
  public void adapterResponseInfo_withNonStringCredentials_convertsToStringsAndSkipsNull() {
    final Bundle credentials = new Bundle();
    credentials.putString("string_key", "abc");
    credentials.putBoolean("bool_key", true);
    credentials.putInt("int_key", 42);
    credentials.putDouble("double_key", 1.5);
    credentials.putString("null_key", null);

    final AdSourceResponseInfo sdkInfo =
        new AdSourceResponseInfo(
            "com.example.Adapter",
            123L,
            null,
            credentials,
            "Example",
            "id-1",
            "Instance",
            "inst-1");

    final FlutterAdapterResponseInfo flutterInfo = new FlutterAdapterResponseInfo(sdkInfo);
    final Map<String, String> mapping = flutterInfo.getAdUnitMapping();

    assertEquals("abc", mapping.get("string_key"));
    assertEquals("true", mapping.get("bool_key"));
    assertEquals("42", mapping.get("int_key"));
    assertEquals("1.5", mapping.get("double_key"));
    assertFalse(mapping.containsKey("null_key"));

    final AdMessageCodec codec =
        new AdMessageCodec(
            mock(Context.class),
            mock(AdSizeFactory.class),
            mock(FlutterRequestAgentProvider.class));
    final ByteBuffer encoded = codec.encodeMessage(flutterInfo);
    final FlutterAdapterResponseInfo decoded =
        (FlutterAdapterResponseInfo) codec.decodeMessage((ByteBuffer) encoded.position(0));
    assertEquals(flutterInfo, decoded);
  }
}
