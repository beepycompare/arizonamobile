package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
public final class C0126b implements InterfaceC0110a9 {
    public final AESEncrypter f899a;

    public C0126b() {
        this(new C0100a(Na.k().g()));
    }

    @Override
    public final S8 a(C0236f6 c0236f6) {
        byte[] encrypt;
        String encodeToString;
        String value = c0236f6.getValue();
        if (!TextUtils.isEmpty(value)) {
            try {
                encrypt = this.f899a.encrypt(value.getBytes("UTF-8"));
            } catch (Throwable unused) {
            }
            if (encrypt != null) {
                encodeToString = Base64.encodeToString(encrypt, 0);
                c0236f6.setValue(encodeToString);
                return new S8(c0236f6, EnumC0162c9.AES_VALUE_ENCRYPTION);
            }
        }
        encodeToString = null;
        c0236f6.setValue(encodeToString);
        return new S8(c0236f6, EnumC0162c9.AES_VALUE_ENCRYPTION);
    }

    public C0126b(C0100a c0100a) {
        this(new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, c0100a.b(), c0100a.a()));
    }

    public C0126b(AESEncrypter aESEncrypter) {
        this.f899a = aESEncrypter;
    }

    @Override
    public final byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr != null && bArr.length > 0) {
            try {
                return this.f899a.decrypt(Base64.decode(bArr, 0));
            } catch (Throwable unused) {
            }
        }
        return bArr2;
    }

    public final EnumC0162c9 a() {
        return EnumC0162c9.AES_VALUE_ENCRYPTION;
    }
}
