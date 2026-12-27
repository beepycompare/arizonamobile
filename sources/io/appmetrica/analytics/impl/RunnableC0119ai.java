package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;
public final class RunnableC0119ai implements Runnable {
    public final String f896a;
    public final List b;
    public final Ai c;

    public RunnableC0119ai(Ai ai, String str, List list) {
        this.c = ai;
        this.f896a = str;
        this.b = list;
    }

    @Override
    public final void run() {
        Ai ai = this.c;
        Ai.a(ai.f468a, ai.d, ai.e).reportEvent(this.f896a, CollectionUtils.getMapFromList(this.b));
    }
}
