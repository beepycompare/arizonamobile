package io.appmetrica.analytics.impl;
public final class C0380kl {
    public final long f1077a;
    public final int b;
    public final long c;
    public final boolean d;

    public C0380kl(long j, int i, long j2, boolean z) {
        this.f1077a = j;
        this.b = i;
        this.c = j2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0380kl) {
            C0380kl c0380kl = (C0380kl) obj;
            return this.f1077a == c0380kl.f1077a && this.b == c0380kl.b && this.c == c0380kl.c && this.d == c0380kl.d;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.c);
        return Boolean.hashCode(this.d) + ((hashCode + (((Long.hashCode(this.f1077a) * 31) + this.b) * 31)) * 31);
    }
}
