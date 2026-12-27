package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class N6 implements ProtobufConverter {
    public final Ug f683a;

    public N6() {
        this(new Ug());
    }

    @Override
    public final C0443n6 fromModel(M6 m6) {
        C0443n6 fromModel = this.f683a.fromModel(m6.f663a);
        fromModel.g = 1;
        C0417m6 c0417m6 = new C0417m6();
        fromModel.h = c0417m6;
        c0417m6.f1097a = StringUtils.correctIllFormedString(m6.b);
        return fromModel;
    }

    @Override
    public final Object toModel(Object obj) {
        C0443n6 c0443n6 = (C0443n6) obj;
        throw new UnsupportedOperationException();
    }

    public N6(Ug ug) {
        this.f683a = ug;
    }

    public final M6 a(C0443n6 c0443n6) {
        throw new UnsupportedOperationException();
    }
}
