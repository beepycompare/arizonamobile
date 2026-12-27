package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.io.GZIPCompressor;
import java.util.Arrays;
public final class C0311i3 {
    public final C0285h3 f1031a;
    public final GZIPCompressor b;

    public C0311i3() {
        this(new C0285h3(), new GZIPCompressor());
    }

    public final byte[] a(byte[] bArr) {
        try {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
            C0285h3 c0285h3 = this.f1031a;
            byte[] bytes = "hBnBQbZrmjPXEWVJ".getBytes();
            c0285h3.getClass();
            AESEncrypter aESEncrypter = new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, bytes, copyOfRange);
            if (bArr != null && bArr.length != 0) {
                return this.b.uncompress(aESEncrypter.decrypt(bArr, 16, bArr.length - 16));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public C0311i3(C0285h3 c0285h3, GZIPCompressor gZIPCompressor) {
        this.f1031a = c0285h3;
        this.b = gZIPCompressor;
    }
}
