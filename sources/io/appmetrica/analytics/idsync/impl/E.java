package io.appmetrica.analytics.idsync.impl;

import kotlin.jvm.internal.Intrinsics;
public final class E {
    public final String f420a;
    public final long b;
    public final A c;

    public E(String str, long j, A a2) {
        this.f420a = str;
        this.b = j;
        this.c = a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof E) {
            E e = (E) obj;
            return Intrinsics.areEqual(this.f420a, e.f420a) && this.b == e.b && this.c == e.c;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.b);
        return this.c.hashCode() + ((hashCode + (this.f420a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "RequestState(type=" + this.f420a + ", lastAttempt=" + this.b + ", lastAttemptResult=" + this.c + ')';
    }
}
