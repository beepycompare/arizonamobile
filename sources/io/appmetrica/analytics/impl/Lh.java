package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
public final class Lh {
    public final long f655a;
    public final C0757z9 b;
    public final int c;

    public Lh(long j, C0757z9 c0757z9, int i) {
        this.f655a = j;
        this.b = c0757z9;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Lh) {
            Lh lh = (Lh) obj;
            return this.f655a == lh.f655a && Intrinsics.areEqual(this.b, lh.b) && this.c == lh.c;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return Integer.hashCode(this.c) + ((hashCode + (Long.hashCode(this.f655a) * 31)) * 31);
    }

    public final String toString() {
        return "SessionCandidate(sessionId=" + this.f655a + ", sessionDesc=" + this.b + ", sessionTypeCode=" + this.c + ')';
    }
}
