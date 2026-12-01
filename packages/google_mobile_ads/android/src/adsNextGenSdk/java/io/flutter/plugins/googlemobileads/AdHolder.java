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

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.ads.mobile.sdk.common.Ad;

/**
 * Owns the lifetime of a single Next-Gen SDK {@link Ad} on behalf of a {@link FlutterAd}.
 *
 * <p>Guarantees that the ad is destroyed exactly once after {@link #dispose()}:
 *
 * <ul>
 *   <li>An ad delivered after {@link #dispose()} (late load) is destroyed immediately and rejected.
 *   <li>An ad that is on screen when {@link #dispose()} is called is destroyed only once its
 *       full-screen content ends ({@link #onShowEnded()}), so the user is never left on a torn
 *       down creative.
 * </ul>
 *
 * <p>SDK load and event callbacks hold a strong reference to this holder (instead of the {@link
 * FlutterAd}), so it keeps working after the {@link FlutterAd} has been garbage collected. It only
 * references the SDK ad, so holding it from SDK callbacks cannot leak the plugin or activity.
 *
 * <p>All methods are thread-safe: SDK callbacks arrive on background threads while {@link
 * #dispose()} and show calls arrive on the platform thread.
 */
final class AdHolder<T extends Ad> {
  @Nullable private T ad;
  private boolean disposed;
  private boolean showing;

  /**
   * Stores a freshly loaded ad. Returns {@code false} and destroys {@code loadedAd} if this holder
   * was already disposed, in which case the caller must not use or announce the ad.
   */
  boolean setLoadedAd(@NonNull T loadedAd) {
    synchronized (this) {
      if (!disposed) {
        ad = loadedAd;
        return true;
      }
    }
    loadedAd.destroy();
    return false;
  }

  /** Returns the loaded ad, or {@code null} if none is loaded or the holder was disposed. */
  @Nullable
  synchronized T get() {
    return disposed ? null : ad;
  }

  /** Call right before showing the ad. */
  synchronized void onShowStarted() {
    showing = true;
  }

  /** Call when full-screen content was dismissed or failed to show. */
  void onShowEnded() {
    T toDestroy;
    synchronized (this) {
      showing = false;
      toDestroy = disposed ? ad : null;
      if (disposed) {
        ad = null;
      }
    }
    if (toDestroy != null) {
      toDestroy.destroy();
    }
  }

  /** Destroys the ad now, or as soon as its full-screen content ends if it is on screen. */
  void dispose() {
    T toDestroy;
    synchronized (this) {
      disposed = true;
      if (showing) {
        return;
      }
      toDestroy = ad;
      ad = null;
    }
    if (toDestroy != null) {
      toDestroy.destroy();
    }
  }
}
