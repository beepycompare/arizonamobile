package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
public final class RunnableC0403li implements Runnable {
    public final ECommerceEvent f1086a;
    public final Ai b;

    public RunnableC0403li(Ai ai, ECommerceEvent eCommerceEvent) {
        this.b = ai;
        this.f1086a = eCommerceEvent;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f465a, ai.d, ai.e).reportECommerce(this.f1086a);
    }
}
