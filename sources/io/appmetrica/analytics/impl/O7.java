package io.appmetrica.analytics.impl;
public final class O7 {
    public final long f704a;
    public final int b;

    public O7(long j, int i) {
        this.f704a = j;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof O7) {
            O7 o7 = (O7) obj;
            return this.f704a == o7.f704a && this.b == o7.b;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.f704a) * 31);
    }

    public final String toString() {
        return "DecimalProtoModel(mantissa=" + this.f704a + ", exponent=" + this.b + ')';
    }
}
