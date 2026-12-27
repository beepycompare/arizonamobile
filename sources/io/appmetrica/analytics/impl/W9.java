package io.appmetrica.analytics.impl;
public final class W9 {
    public final long f830a;

    public W9(long j) {
        this.f830a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof W9) && this.f830a == ((W9) obj).f830a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f830a);
    }

    public final String toString() {
        return "ExternalAttributionConfig(collectingInterval=" + this.f830a + ')';
    }
}
