package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class C0101a0 implements Converter {
    public final N7 f882a;
    public final Va b;

    public C0101a0() {
        this(new N7(), new Va(20));
    }

    @Override
    public final Xi fromModel(C0127b0 c0127b0) {
        C0652v8 c0652v8 = new C0652v8();
        c0652v8.b = this.f882a.fromModel(c0127b0.f900a);
        C0513po a2 = this.b.a(c0127b0.b);
        c0652v8.f1249a = StringUtils.getUTF8Bytes((String) a2.f1157a);
        return new Xi(c0652v8, new C0518q3(C0518q3.b(a2)));
    }

    @Override
    public final Object toModel(Object obj) {
        Xi xi = (Xi) obj;
        throw new UnsupportedOperationException();
    }

    public C0101a0(N7 n7, Va va) {
        this.f882a = n7;
        this.b = va;
    }

    public final C0127b0 a(Xi xi) {
        throw new UnsupportedOperationException();
    }
}
