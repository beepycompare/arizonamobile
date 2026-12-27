package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class Y implements ProtobufConverter {
    public final C0125ao f853a;

    public Y(C0125ao c0125ao) {
        this.f853a = c0125ao;
    }

    @Override
    public final C0288h6 fromModel(X x) {
        C0288h6 c0288h6 = new C0288h6();
        Zn zn = x.f840a;
        if (zn != null) {
            c0288h6.f1015a = this.f853a.fromModel(zn);
        }
        c0288h6.b = new C0521q6[x.b.size()];
        int i = 0;
        for (Zn zn2 : x.b) {
            c0288h6.b[i] = this.f853a.fromModel(zn2);
            i++;
        }
        String str = x.c;
        if (str != null) {
            c0288h6.c = str;
        }
        return c0288h6;
    }

    @Override
    public final Object toModel(Object obj) {
        C0288h6 c0288h6 = (C0288h6) obj;
        throw new UnsupportedOperationException();
    }

    public final X a(C0288h6 c0288h6) {
        throw new UnsupportedOperationException();
    }
}
