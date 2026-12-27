package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ListConverter;
import java.util.List;
public final class C0201dm implements ListConverter {
    public final C0226em f953a = new C0226em();

    @Override
    public final C0495p6[] fromModel(List<C0252fm> list) {
        C0495p6[] c0495p6Arr = new C0495p6[list.size()];
        int i = 0;
        for (C0252fm c0252fm : list) {
            c0495p6Arr[i] = this.f953a.fromModel(c0252fm);
            i++;
        }
        return c0495p6Arr;
    }

    @Override
    public final Object toModel(Object obj) {
        C0495p6[] c0495p6Arr = (C0495p6[]) obj;
        throw new UnsupportedOperationException();
    }

    public final List<C0252fm> a(C0495p6[] c0495p6Arr) {
        throw new UnsupportedOperationException();
    }
}
