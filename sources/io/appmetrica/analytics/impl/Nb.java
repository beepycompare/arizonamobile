package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
public final class Nb implements Converter {
    public final C0450nd f689a;

    public Nb() {
        this(new C0450nd(new C0642uo()));
    }

    @Override
    public final byte[] fromModel(C0616to c0616to) {
        return MessageNano.toByteArray((MessageNano) this.f689a.f1121a.fromModel(c0616to));
    }

    @Override
    public final Object toModel(Object obj) {
        byte[] bArr = (byte[]) obj;
        throw new UnsupportedOperationException();
    }

    public Nb(C0450nd c0450nd) {
        this.f689a = c0450nd;
    }

    public final C0616to a(byte[] bArr) {
        throw new UnsupportedOperationException();
    }
}
