package io.appmetrica.analytics.impl;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0330in {
    public final long f1044a;

    public C0330in(long j) {
        this.f1044a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C0330in.class == obj.getClass() && this.f1044a == ((C0330in) obj).f1044a;
    }

    public final int hashCode() {
        long j = this.f1044a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "StatSending{disabledReportingInterval=" + this.f1044a + AbstractJsonLexerKt.END_OBJ;
    }
}
