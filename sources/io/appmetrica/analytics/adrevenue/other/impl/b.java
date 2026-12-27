package io.appmetrica.analytics.adrevenue.other.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
public final class b implements Converter {
    @Override
    public final c fromModel(j jVar) {
        c cVar = new c();
        cVar.f243a = jVar.f248a;
        cVar.b = jVar.b;
        return cVar;
    }

    @Override
    public final Object toModel(Object obj) {
        c cVar = (c) obj;
        return new j(cVar.f243a, cVar.b);
    }

    public final j a(c cVar) {
        return new j(cVar.f243a, cVar.b);
    }
}
