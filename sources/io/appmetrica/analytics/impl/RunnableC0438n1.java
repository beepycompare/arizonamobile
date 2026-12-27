package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;
public final class RunnableC0438n1 implements Runnable {
    public final List f1109a;
    public final C0645v1 b;

    public RunnableC0438n1(C0645v1 c0645v1, List list) {
        this.b = c0645v1;
        this.f1109a = list;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).reportAnr(CollectionUtils.getMapFromList(this.f1109a));
    }
}
