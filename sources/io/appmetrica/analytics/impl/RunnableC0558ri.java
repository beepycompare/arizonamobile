package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
public final class RunnableC0558ri implements Runnable {
    public final AdRevenue f1188a;
    public final boolean b;
    public final Ai c;

    public RunnableC0558ri(Ai ai, AdRevenue adRevenue, boolean z) {
        this.c = ai;
        this.f1188a = adRevenue;
        this.b = z;
    }

    @Override
    public final void run() {
        Ai ai = this.c;
        Ai.a(ai.f465a, ai.d, ai.e).reportAdRevenue(this.f1188a, this.b);
    }
}
