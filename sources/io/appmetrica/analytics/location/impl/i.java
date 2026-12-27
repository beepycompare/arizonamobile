package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.CacheArguments;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import kotlin.jvm.internal.Intrinsics;
public final class i {
    public final LocationFilter f1341a;
    public final CacheArguments b;

    public i(LocationFilter locationFilter, CacheArguments cacheArguments) {
        this.f1341a = locationFilter;
        this.b = cacheArguments;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (Intrinsics.areEqual(i.class, obj != null ? obj.getClass() : null)) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.appmetrica.analytics.location.impl.LocationConfig");
            i iVar = (i) obj;
            return Intrinsics.areEqual(this.f1341a, iVar.f1341a) && Intrinsics.areEqual(this.b, iVar.b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f1341a.hashCode() * 31);
    }

    public final String toString() {
        return "LocationConfig(locationFilter=" + this.f1341a + ", cacheArguments=" + this.b + ')';
    }

    public i() {
        this(new LocationFilter(0L, 0.0f, 3, null), new CacheArguments(0L, 0L, 3, null));
    }
}
