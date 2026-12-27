package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.List;
public final class C0125ao implements ProtobufConverter {
    public final C0201dm f897a;

    public C0125ao() {
        this(new C0201dm());
    }

    @Override
    public final C0521q6 fromModel(Zn zn) {
        C0521q6 c0521q6 = new C0521q6();
        Integer num = zn.e;
        c0521q6.e = num == null ? -1 : num.intValue();
        c0521q6.d = zn.d;
        c0521q6.b = zn.b;
        c0521q6.f1165a = zn.f879a;
        c0521q6.c = zn.c;
        C0201dm c0201dm = this.f897a;
        List<StackTraceElement> list = zn.f;
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : list) {
            arrayList.add(new C0252fm(stackTraceElement));
        }
        c0521q6.f = c0201dm.fromModel(arrayList);
        return c0521q6;
    }

    @Override
    public final Object toModel(Object obj) {
        C0521q6 c0521q6 = (C0521q6) obj;
        throw new UnsupportedOperationException();
    }

    public C0125ao(C0201dm c0201dm) {
        this.f897a = c0201dm;
    }

    public final Zn a(C0521q6 c0521q6) {
        throw new UnsupportedOperationException();
    }
}
