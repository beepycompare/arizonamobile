package io.appmetrica.analytics.impl;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0595t3 {
    public final long f1215a;

    public C0595t3(long j) {
        this.f1215a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C0595t3.class == obj.getClass() && this.f1215a == ((C0595t3) obj).f1215a;
    }

    public final int hashCode() {
        long j = this.f1215a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "CacheControl{lastKnownLocationTtl=" + this.f1215a + AbstractJsonLexerKt.END_OBJ;
    }
}
