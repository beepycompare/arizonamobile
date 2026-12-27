package io.appmetrica.analytics.adrevenue.other.impl;
public final class e {
    public final boolean f244a;
    public final boolean b;

    public e(boolean z, boolean z2) {
        this.f244a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            return this.f244a == eVar.f244a && this.b == eVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f244a) * 31);
    }

    public final String toString() {
        return "ClientSideAdRevenueOtherConfig(enabled=" + this.f244a + ", includeSource=" + this.b + ')';
    }
}
