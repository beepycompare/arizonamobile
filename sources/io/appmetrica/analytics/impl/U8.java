package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.StateSerializer;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.io.IOException;
public class U8 implements StateSerializer {
    public final StateSerializer f794a;
    public final AESEncrypter b;

    public U8(StateSerializer<Object> stateSerializer, AESEncrypter aESEncrypter) {
        this.f794a = stateSerializer;
        this.b = aESEncrypter;
    }

    @Override
    public final Object defaultValue() {
        return this.f794a.defaultValue();
    }

    @Override
    public final byte[] toByteArray(Object obj) {
        try {
            return this.b.encrypt(this.f794a.toByteArray(obj));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    @Override
    public final Object toState(byte[] bArr) throws IOException {
        try {
            return this.f794a.toState(this.b.decrypt(bArr));
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }
}
