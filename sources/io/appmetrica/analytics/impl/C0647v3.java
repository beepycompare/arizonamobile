package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class C0647v3 implements ProtobufConverter {
    public final Qm a(C0595t3 c0595t3) {
        Qm qm = new Qm();
        qm.f744a = c0595t3.f1215a;
        return qm;
    }

    @Override
    public final Object fromModel(Object obj) {
        Qm qm = new Qm();
        qm.f744a = ((C0595t3) obj).f1215a;
        return qm;
    }

    @Override
    public final Object toModel(Object obj) {
        return new C0595t3(((Qm) obj).f744a);
    }

    public final C0595t3 a(Qm qm) {
        return new C0595t3(qm.f744a);
    }
}
