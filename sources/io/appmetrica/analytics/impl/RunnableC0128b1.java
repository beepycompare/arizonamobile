package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
public final class RunnableC0128b1 implements Runnable {
    public final DeferredDeeplinkParametersListener f904a;
    public final C0645v1 b;

    public RunnableC0128b1(C0645v1 c0645v1, DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.b = c0645v1;
        this.f904a = deferredDeeplinkParametersListener;
    }

    @Override
    public final void run() {
        this.b.f1248a.getClass();
        A0 a0 = A0.e;
        a0.f().a(this.f904a);
    }
}
