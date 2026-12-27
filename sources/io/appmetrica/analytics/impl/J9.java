package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
public final class J9 implements ProtobufConverter {
    @Override
    public final H9 fromModel(I9 i9) {
        H9 h9 = new H9();
        String str = i9.f596a;
        if (str != null) {
            h9.f580a = str.getBytes();
        }
        return h9;
    }

    @Override
    public final I9 toModel(H9 h9) {
        return new I9(new String(h9.f580a));
    }
}
