package io.appmetrica.analytics.impl;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class Xi implements InterfaceC0543r3 {
    public final Object f846a;
    public final InterfaceC0543r3 b;

    public Xi(Object obj, InterfaceC0543r3 interfaceC0543r3) {
        this.f846a = obj;
        this.b = interfaceC0543r3;
    }

    @Override
    public final int getBytesTruncated() {
        return this.b.getBytesTruncated();
    }

    public final String toString() {
        return "Result{result=" + this.f846a + ", metaInfo=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
