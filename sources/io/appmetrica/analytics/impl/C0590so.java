package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
public final class C0590so implements Wo {
    public final C0136b9 f1207a;

    public C0590so() {
        this(new C0136b9());
    }

    @Override
    public final byte[] a(C0291h9 c0291h9, Eh eh) {
        byte[] bArr = new byte[0];
        try {
            bArr = Base64Utils.decompressBase64GzipAsBytes(c0291h9.b);
        } catch (Throwable unused) {
        }
        byte[] a2 = ((InterfaceC0110a9) this.f1207a.f909a.a(c0291h9.o)).a(bArr);
        return a2 == null ? new byte[0] : a2;
    }

    public C0590so(C0136b9 c0136b9) {
        this.f1207a = c0136b9;
    }

    public final C0136b9 a() {
        return this.f1207a;
    }
}
