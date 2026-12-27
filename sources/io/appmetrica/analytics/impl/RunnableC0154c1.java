package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkListener;
public final class RunnableC0154c1 implements Runnable {
    public final DeferredDeeplinkListener f923a;
    public final C0645v1 b;

    public RunnableC0154c1(C0645v1 c0645v1, DeferredDeeplinkListener deferredDeeplinkListener) {
        this.b = c0645v1;
        this.f923a = deferredDeeplinkListener;
    }

    @Override
    public final void run() {
        this.b.f1248a.getClass();
        A0 a0 = A0.e;
        a0.f().a(this.f923a);
    }
}
