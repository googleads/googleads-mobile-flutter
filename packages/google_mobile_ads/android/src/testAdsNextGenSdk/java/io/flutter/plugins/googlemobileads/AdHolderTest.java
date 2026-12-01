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

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

@RunWith(JUnit4.class)
public class AdHolderTest {

  @Test
  public void dispose_destroysLoadedAdOnce() {
    AdHolder<Ad> holder = new AdHolder<>();
    Ad ad = mock(Ad.class);
    assertTrue(holder.setLoadedAd(ad));
    assertSame(ad, holder.get());

    holder.dispose();
    holder.dispose();

    verify(ad).destroy();
    assertNull(holder.get());
  }

  @Test
  public void setLoadedAd_afterDispose_destroysAndRejects() {
    AdHolder<Ad> holder = new AdHolder<>();
    holder.dispose();
    Ad late = mock(Ad.class);

    assertFalse(holder.setLoadedAd(late));
    verify(late).destroy();
    assertNull(holder.get());
  }

  @Test
  public void dispose_whileShowing_defersDestroyUntilShowEnds() {
    AdHolder<Ad> holder = new AdHolder<>();
    Ad ad = mock(Ad.class);
    holder.setLoadedAd(ad);
    holder.onShowStarted();

    holder.dispose();
    verify(ad, never()).destroy();
    assertNull(holder.get());

    holder.onShowEnded();
    holder.onShowEnded();
    verify(ad).destroy();
  }

  @Test
  public void showEnded_withoutDispose_keepsAd() {
    AdHolder<Ad> holder = new AdHolder<>();
    Ad ad = mock(Ad.class);
    holder.setLoadedAd(ad);
    holder.onShowStarted();
    holder.onShowEnded();

    verify(ad, never()).destroy();
    holder.dispose();
    verify(ad).destroy();
  }
}
