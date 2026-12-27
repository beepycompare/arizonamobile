package io.appmetrica.analytics.impl;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public class C0518q3 implements InterfaceC0543r3 {
    public final int f1165a;

    public C0518q3(int i) {
        this.f1165a = i;
    }

    public static InterfaceC0543r3 a(InterfaceC0543r3... interfaceC0543r3Arr) {
        return new C0518q3(b(interfaceC0543r3Arr));
    }

    public static int b(InterfaceC0543r3... interfaceC0543r3Arr) {
        int i = 0;
        for (InterfaceC0543r3 interfaceC0543r3 : interfaceC0543r3Arr) {
            if (interfaceC0543r3 != null) {
                i = interfaceC0543r3.getBytesTruncated() + i;
            }
        }
        return i;
    }

    @Override
    public final int getBytesTruncated() {
        return this.f1165a;
    }

    public String toString() {
        return "BytesTruncatedInfo{bytesTruncated=" + this.f1165a + AbstractJsonLexerKt.END_OBJ;
    }
}
