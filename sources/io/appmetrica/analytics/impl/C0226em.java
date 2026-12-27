package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
public final class C0226em implements ProtobufConverter {
    @Override
    public final C0495p6 fromModel(C0252fm c0252fm) {
        C0495p6 c0495p6 = new C0495p6();
        c0495p6.f1150a = (String) WrapUtils.getOrDefault(c0252fm.f992a, c0495p6.f1150a);
        c0495p6.b = (String) WrapUtils.getOrDefault(c0252fm.b, c0495p6.b);
        c0495p6.c = ((Integer) WrapUtils.getOrDefault(c0252fm.c, Integer.valueOf(c0495p6.c))).intValue();
        c0495p6.f = ((Integer) WrapUtils.getOrDefault(c0252fm.d, Integer.valueOf(c0495p6.f))).intValue();
        c0495p6.d = (String) WrapUtils.getOrDefault(c0252fm.e, c0495p6.d);
        c0495p6.e = ((Boolean) WrapUtils.getOrDefault(c0252fm.f, Boolean.valueOf(c0495p6.e))).booleanValue();
        return c0495p6;
    }

    @Override
    public final Object toModel(Object obj) {
        C0495p6 c0495p6 = (C0495p6) obj;
        throw new UnsupportedOperationException();
    }

    public final C0252fm a(C0495p6 c0495p6) {
        throw new UnsupportedOperationException();
    }
}
