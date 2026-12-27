package io.appmetrica.analytics.impl;
public final class RunnableC0222ei implements Runnable {
    public final Ai f969a;

    public RunnableC0222ei(Ai ai) {
        this.f969a = ai;
    }

    @Override
    public final void run() {
        Ai ai = this.f969a;
        Ai.a(ai.f465a, ai.d, ai.e).resumeSession();
    }
}
