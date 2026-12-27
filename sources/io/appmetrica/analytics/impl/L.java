package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
public final class L {
    public final M f639a;
    public final M b;
    public final M c;

    public L(M m, M m2, M m3) {
        this.f639a = m;
        this.b = m2;
        this.c = m3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (Intrinsics.areEqual(L.class, obj != null ? obj.getClass() : null)) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.appmetrica.analytics.impl.id.AdvIdGetterController.CanTrackIdentifiers");
            L l = (L) obj;
            return this.f639a == l.f639a && this.b == l.b && this.c == l.c;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f639a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CanTrackIdentifiers(canTrackGaid=" + this.f639a + ", canTrackHoaid=" + this.b + ", canTrackYandexAdvId=" + this.c + ')';
    }
}
