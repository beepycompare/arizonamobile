package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class Ca implements ProtobufConverter {
    public final Ne f500a;

    public Ca() {
        this(new C0640um());
    }

    @Override
    public final Tm fromModel(C4 c4) {
        Tm tm = new Tm();
        tm.b = c4.b;
        tm.f788a = c4.f494a;
        tm.c = c4.c;
        tm.d = c4.d;
        tm.e = c4.e;
        tm.f = this.f500a.a(c4.f);
        return tm;
    }

    public Ca(C0640um c0640um) {
        this.f500a = c0640um;
    }

    @Override
    public final C4 toModel(Tm tm) {
        A4 a4 = new A4();
        a4.d = tm.d;
        a4.c = tm.c;
        a4.b = tm.b;
        a4.f457a = tm.f788a;
        a4.e = tm.e;
        a4.f = this.f500a.a(tm.f);
        return new C4(a4);
    }
}
