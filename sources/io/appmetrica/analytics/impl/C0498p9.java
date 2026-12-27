package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;
public final class C0498p9 extends AbstractC0524q9 {
    public final List f1152a;

    public C0498p9(List<Object> list) {
        this.f1152a = CollectionUtils.unmodifiableListCopy(list);
    }

    public final List<Object> a() {
        return this.f1152a;
    }
}
