package io.appmetrica.analytics.impl;
public final class C0227en {
    public final int f973a;

    public C0227en(int i) {
        this.f973a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0227en) && this.f973a == ((C0227en) obj).f973a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f973a);
    }

    public final String toString() {
        return "StartupUpdateConfig(intervalSeconds=" + this.f973a + ')';
    }
}
