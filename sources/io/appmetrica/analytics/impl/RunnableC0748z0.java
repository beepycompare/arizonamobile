package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
public final class RunnableC0748z0 implements Runnable {
    public final A0 f1311a;

    public RunnableC0748z0(A0 a0) {
        this.f1311a = a0;
    }

    @Override
    public final void run() {
        C0570s4.l().c.a().executeDelayed(new RunnableC0697x1(this.f1311a.f454a), TimeUnit.SECONDS.toMillis(5L));
    }
}
