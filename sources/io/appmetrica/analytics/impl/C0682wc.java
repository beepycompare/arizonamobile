package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import java.util.List;
import kotlin.collections.CollectionsKt;
public final class C0682wc implements PermissionStrategy, LocationControllerObserver {
    public static final C0656vc b = new C0656vc();
    public static final List c = CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
    public volatile boolean f1271a;

    @Override
    public final boolean forbidUsePermission(String str) {
        if (c.contains(str)) {
            return !this.f1271a;
        }
        return false;
    }

    @Override
    public final void startLocationTracking() {
        this.f1271a = true;
    }

    @Override
    public final void stopLocationTracking() {
        this.f1271a = false;
    }

    public final String toString() {
        return "LocationFlagStrategy(enabled=" + this.f1271a + ", locationPermissions=" + c + ')';
    }
}
