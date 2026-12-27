package io.appmetrica.analytics.impl;
public final class O7 {
    public final long f701a;
    public final int b;

    public O7(long j, int i) {
        this.f701a = j;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof O7) {
            O7 o7 = (O7) obj;
            return this.f701a == o7.f701a && this.b == o7.b;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.f701a) * 31);
    }

    public final String toString() {
        return "DecimalProtoModel(mantissa=" + this.f701a + ", exponent=" + this.b + ')';
    }
}
