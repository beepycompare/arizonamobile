package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class X {
    public final Zn f837a;
    public final List b;
    public final String c;

    public X(Zn zn, ArrayList arrayList, String str) {
        this.f837a = zn;
        this.b = arrayList == null ? Collections.emptyList() : CollectionUtils.unmodifiableListCopy(arrayList);
        this.c = str;
    }
}
