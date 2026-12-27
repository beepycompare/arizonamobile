package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
public final class C0342j9 implements ProtobufConverter {
    public static O9 a(C0317i9 c0317i9) {
        O9 o9 = new O9();
        o9.d = new int[c0317i9.b.size()];
        int i = 0;
        for (Integer num : c0317i9.b) {
            o9.d[i] = num.intValue();
            i++;
        }
        o9.c = c0317i9.d;
        o9.b = c0317i9.c;
        o9.f703a = c0317i9.f1034a;
        return o9;
    }

    @Override
    public final Object fromModel(Object obj) {
        return a((C0317i9) obj);
    }

    @Override
    public final Object toModel(Object obj) {
        O9 o9 = (O9) obj;
        return new C0317i9(o9.f703a, o9.b, o9.c, CollectionUtils.hashSetFromIntArray(o9.d));
    }
}
