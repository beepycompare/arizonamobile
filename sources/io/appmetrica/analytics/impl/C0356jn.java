package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class C0356jn implements ProtobufConverter {
    public final Xm a(C0330in c0330in) {
        Xm xm = new Xm();
        xm.f850a = c0330in.f1047a;
        return xm;
    }

    @Override
    public final Object fromModel(Object obj) {
        Xm xm = new Xm();
        xm.f850a = ((C0330in) obj).f1047a;
        return xm;
    }

    @Override
    public final Object toModel(Object obj) {
        return new C0330in(((Xm) obj).f850a);
    }

    public final C0330in a(Xm xm) {
        return new C0330in(xm.f850a);
    }
}
