package io.appmetrica.analytics.impl;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0513po implements InterfaceC0543r3 {
    public final Object f1160a;
    public final InterfaceC0543r3 b;

    public C0513po(Object obj, InterfaceC0543r3 interfaceC0543r3) {
        this.f1160a = obj;
        this.b = interfaceC0543r3;
    }

    @Override
    public final int getBytesTruncated() {
        return this.b.getBytesTruncated();
    }

    public final String toString() {
        return "TrimmingResult{value=" + this.f1160a + ", metaInfo=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
