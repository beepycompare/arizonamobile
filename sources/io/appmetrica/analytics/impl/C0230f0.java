package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class C0230f0 implements ProtobufConverter {
    public final Y f978a;
    public final C0702x6 b;

    public C0230f0() {
        this(new Y(new C0125ao()), new C0702x6());
    }

    @Override
    public final C0314i6 fromModel(C0204e0 c0204e0) {
        C0314i6 c0314i6 = new C0314i6();
        c0314i6.f1036a = this.f978a.fromModel(c0204e0.f960a);
        String str = c0204e0.b;
        if (str != null) {
            c0314i6.b = str;
        }
        c0314i6.c = this.b.a(c0204e0.c);
        return c0314i6;
    }

    @Override
    public final Object toModel(Object obj) {
        C0314i6 c0314i6 = (C0314i6) obj;
        throw new UnsupportedOperationException();
    }

    public C0230f0(Y y, C0702x6 c0702x6) {
        this.f978a = y;
        this.b = c0702x6;
    }

    public final C0204e0 a(C0314i6 c0314i6) {
        throw new UnsupportedOperationException();
    }
}
