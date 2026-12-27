package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
public final class RunnableC0102a1 implements Runnable {
    public final ECommerceEvent f883a;
    public final C0645v1 b;

    public RunnableC0102a1(C0645v1 c0645v1, ECommerceEvent eCommerceEvent) {
        this.b = c0645v1;
        this.f883a = eCommerceEvent;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).reportECommerce(this.f883a);
    }
}
