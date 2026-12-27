package io.appmetrica.analytics.impl;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0595t3 {
    public final long f1212a;

    public C0595t3(long j) {
        this.f1212a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C0595t3.class == obj.getClass() && this.f1212a == ((C0595t3) obj).f1212a;
    }

    public final int hashCode() {
        long j = this.f1212a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "CacheControl{lastKnownLocationTtl=" + this.f1212a + AbstractJsonLexerKt.END_OBJ;
    }
}
