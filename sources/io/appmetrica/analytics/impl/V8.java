package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class V8 implements Wo {
    public final C0136b9 f813a;

    public V8() {
        this(new C0136b9());
    }

    @Override
    public final byte[] a(C0291h9 c0291h9, Eh eh) {
        byte[] bArr;
        String str = c0291h9.b;
        if (str != null) {
            bArr = StringUtils.getUTF8Bytes(str);
        } else {
            bArr = new byte[0];
        }
        C0136b9 c0136b9 = this.f813a;
        return ((InterfaceC0110a9) c0136b9.f912a.a(c0291h9.o)).a(bArr);
    }

    public V8(C0136b9 c0136b9) {
        this.f813a = c0136b9;
    }
}
