package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;
public final class RunnableC0610ti implements Runnable {
    public final List f1225a;
    public final Ai b;

    public RunnableC0610ti(Ai ai, List list) {
        this.b = ai;
        this.f1225a = list;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f468a, ai.d, ai.e).reportAnr(CollectionUtils.getMapFromList(this.f1225a));
    }
}
