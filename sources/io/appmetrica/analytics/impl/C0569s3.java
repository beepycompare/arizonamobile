package io.appmetrica.analytics.impl;

import android.util.Base64;
public final class C0569s3 implements Wo {
    public final C0136b9 f1198a;

    public C0569s3() {
        this(new C0136b9());
    }

    @Override
    public final byte[] a(C0291h9 c0291h9, Eh eh) {
        byte[] bArr = new byte[0];
        String str = c0291h9.b;
        if (str != null) {
            try {
                bArr = Base64.decode(str, 0);
            } catch (Throwable unused) {
            }
        }
        C0136b9 c0136b9 = this.f1198a;
        return ((InterfaceC0110a9) c0136b9.f912a.a(c0291h9.o)).a(bArr);
    }

    public C0569s3(C0136b9 c0136b9) {
        this.f1198a = c0136b9;
    }
}
