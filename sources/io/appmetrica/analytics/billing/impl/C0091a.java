package io.appmetrica.analytics.billing.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
public final class C0091a {
    public final List f266a;
    public final boolean b;

    public C0091a(List list, boolean z) {
        this.f266a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0091a) {
            C0091a c0091a = (C0091a) obj;
            return Intrinsics.areEqual(this.f266a, c0091a.f266a) && this.b == c0091a.b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f266a.hashCode() * 31);
    }

    public final String toString() {
        return "AutoInappCollectingInfo(billingInfos=" + this.f266a + ", firstInappCheckOccurred=" + this.b + ')';
    }
}
