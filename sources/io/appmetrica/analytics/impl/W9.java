package io.appmetrica.analytics.impl;
public final class W9 {
    public final long f827a;

    public W9(long j) {
        this.f827a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof W9) && this.f827a == ((W9) obj).f827a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f827a);
    }

    public final String toString() {
        return "ExternalAttributionConfig(collectingInterval=" + this.f827a + ')';
    }
}
