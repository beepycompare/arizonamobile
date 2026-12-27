package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;
public final class RunnableC0541r1 implements Runnable {
    public final String f1178a;
    public final List b;
    public final C0645v1 c;

    public RunnableC0541r1(C0645v1 c0645v1, String str, List list) {
        this.c = c0645v1;
        this.f1178a = str;
        this.b = list;
    }

    @Override
    public final void run() {
        C0645v1.a(this.c).reportEvent(this.f1178a, CollectionUtils.getMapFromList(this.b));
    }
}
