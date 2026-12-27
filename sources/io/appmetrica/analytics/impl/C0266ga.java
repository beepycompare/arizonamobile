package io.appmetrica.analytics.impl;

import android.util.Base64;
public final class C0266ga implements InterfaceC0110a9 {
    @Override
    public final S8 a(C0236f6 c0236f6) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final byte[] a(byte[] bArr) {
        try {
            return Base64.decode(bArr, 0);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    public final EnumC0162c9 a() {
        return EnumC0162c9.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER;
    }
}
