package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
public final class RunnableC0351ji implements Runnable {
    public final AdRevenue f1055a;
    public final Ai b;

    public RunnableC0351ji(Ai ai, AdRevenue adRevenue) {
        this.b = ai;
        this.f1055a = adRevenue;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f465a, ai.d, ai.e).reportAdRevenue(this.f1055a);
    }
}
