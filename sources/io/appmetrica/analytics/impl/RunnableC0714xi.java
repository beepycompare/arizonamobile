package io.appmetrica.analytics.impl;
public final class RunnableC0714xi implements Runnable {
    public final Ai f1284a;

    public RunnableC0714xi(Ai ai) {
        this.f1284a = ai;
    }

    @Override
    public final void run() {
        Ai ai = this.f1284a;
        Ai.a(ai.f465a, ai.d, ai.e).clearAppEnvironment();
    }
}
