package io.appmetrica.analytics.impl;
public final class C0227en {
    public final int f976a;

    public C0227en(int i) {
        this.f976a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0227en) && this.f976a == ((C0227en) obj).f976a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f976a);
    }

    public final String toString() {
        return "StartupUpdateConfig(intervalSeconds=" + this.f976a + ')';
    }
}
