package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
public final class RunnableC0558ri implements Runnable {
    public final AdRevenue f1191a;
    public final boolean b;
    public final Ai c;

    public RunnableC0558ri(Ai ai, AdRevenue adRevenue, boolean z) {
        this.c = ai;
        this.f1191a = adRevenue;
        this.b = z;
    }

    @Override
    public final void run() {
        Ai ai = this.c;
        Ai.a(ai.f468a, ai.d, ai.e).reportAdRevenue(this.f1191a, this.b);
    }
}
