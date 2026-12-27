package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class X9 implements ProtobufConverter {
    @Override
    public final Sm fromModel(W9 w9) {
        Sm sm = new Sm();
        if (w9 != null) {
            sm.f771a = w9.f827a;
        }
        return sm;
    }

    @Override
    public final Object toModel(Object obj) {
        return new W9(((Sm) obj).f771a);
    }

    public final W9 a(Sm sm) {
        return new W9(sm.f771a);
    }
}
