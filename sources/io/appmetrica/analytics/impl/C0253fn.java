package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class C0253fn implements ProtobufConverter {
    @Override
    public final Wm fromModel(C0227en c0227en) {
        Wm wm = new Wm();
        wm.f835a = c0227en.f973a;
        return wm;
    }

    @Override
    public final Object toModel(Object obj) {
        return new C0227en(((Wm) obj).f835a);
    }

    public final C0227en a(Wm wm) {
        return new C0227en(wm.f835a);
    }
}
