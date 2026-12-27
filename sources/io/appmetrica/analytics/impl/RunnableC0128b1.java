package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
public final class RunnableC0128b1 implements Runnable {
    public final DeferredDeeplinkParametersListener f901a;
    public final C0645v1 b;

    public RunnableC0128b1(C0645v1 c0645v1, DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.b = c0645v1;
        this.f901a = deferredDeeplinkParametersListener;
    }

    @Override
    public final void run() {
        this.b.f1245a.getClass();
        A0 a0 = A0.e;
        a0.f().a(this.f901a);
    }
}
