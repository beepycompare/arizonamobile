package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;
public final class RunnableC0119ai implements Runnable {
    public final String f893a;
    public final List b;
    public final Ai c;

    public RunnableC0119ai(Ai ai, String str, List list) {
        this.c = ai;
        this.f893a = str;
        this.b = list;
    }

    @Override
    public final void run() {
        Ai ai = this.c;
        Ai.a(ai.f465a, ai.d, ai.e).reportEvent(this.f893a, CollectionUtils.getMapFromList(this.b));
    }
}
