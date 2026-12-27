package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;
public final class X0 implements Runnable {
    public final Revenue f841a;
    public final C0645v1 b;

    public X0(C0645v1 c0645v1, Revenue revenue) {
        this.b = c0645v1;
        this.f841a = revenue;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).reportRevenue(this.f841a);
    }
}
