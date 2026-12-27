package io.appmetrica.analytics.location.impl;

import android.location.Location;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.appmetrica.analytics.coreutils.internal.cache.SynchronizedDataCache;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
public final class m extends SynchronizedDataCache {
    public static final long d = 200;
    public static final long e = 50;
    public final l f1345a;
    public static final long b = TimeUnit.SECONDS.toMillis(10);
    public static final long c = TimeUnit.MINUTES.toMillis(2);
    public static final List<String> f = Arrays.asList("gps", "network");

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public m() {
        /*
            r6 = this;
            io.appmetrica.analytics.location.impl.l r1 = new io.appmetrica.analytics.location.impl.l
            long r2 = io.appmetrica.analytics.location.impl.m.c
            r1.<init>(r2)
            long r2 = io.appmetrica.analytics.location.impl.m.b
            r4 = 2
            long r4 = r4 * r2
            r0 = r6
            r0.<init>(r1, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.location.impl.m.<init>():void");
    }

    @Override
    public final boolean shouldUpdate(Location location) {
        if (f.contains(location.getProvider())) {
            return this.mCachedData.isEmpty() || this.mCachedData.shouldUpdateData() || a(location, (Location) this.mCachedData.getData(), this.f1345a.f1344a, 200L);
        }
        return false;
    }

    public m(l lVar, long j, long j2) {
        super(j, j2, FirebaseAnalytics.Param.LOCATION);
        this.f1345a = lVar;
    }

    public static boolean a(Location location, Location location2, long j, long j2) {
        boolean equals;
        if (location2 == null) {
            return true;
        }
        if (location == null) {
            return false;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > j;
        boolean z2 = time < (-j);
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = ((long) accuracy) > j2;
        String provider = location.getProvider();
        String provider2 = location2.getProvider();
        if (provider == null) {
            equals = provider2 == null;
        } else {
            equals = provider.equals(provider2);
        }
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && equals;
        }
        return true;
    }
}
