package io.appmetrica.analytics.impl;
public final class RunnableC0248fi implements Runnable {
    public final Ai f985a;

    public RunnableC0248fi(Ai ai) {
        this.f985a = ai;
    }

    @Override
    public final void run() {
        Ai ai = this.f985a;
        Ai.a(ai.f465a, ai.d, ai.e).pauseSession();
    }
}
