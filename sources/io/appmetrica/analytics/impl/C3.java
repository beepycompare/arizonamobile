package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
public final class C3 implements Converter {
    public final Ua f490a;

    public C3() {
        this(new Ua(20, 100));
    }

    @Override
    public final Xi fromModel(List<String> list) {
        C0513po a2 = this.f490a.a((List<Object>) list);
        C0730y8 c0730y8 = new C0730y8();
        c0730y8.f1294a = StringUtils.getUTF8Bytes((List) a2.f1157a);
        InterfaceC0543r3 interfaceC0543r3 = a2.b;
        int i = ((E4) interfaceC0543r3).f1162a;
        return new Xi(c0730y8, interfaceC0543r3);
    }

    @Override
    public final Object toModel(Object obj) {
        Xi xi = (Xi) obj;
        throw new UnsupportedOperationException();
    }

    public C3(Ua ua) {
        this.f490a = ua;
    }

    public final List<String> a(Xi xi) {
        throw new UnsupportedOperationException();
    }
}
