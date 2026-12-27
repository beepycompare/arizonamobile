package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;
public final class RunnableC0325ii implements Runnable {
    public final Revenue f1042a;
    public final Ai b;

    public RunnableC0325ii(Ai ai, Revenue revenue) {
        this.b = ai;
        this.f1042a = revenue;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f468a, ai.d, ai.e).reportRevenue(this.f1042a);
    }
}
