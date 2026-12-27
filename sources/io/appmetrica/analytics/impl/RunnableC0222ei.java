package io.appmetrica.analytics.impl;
public final class RunnableC0222ei implements Runnable {
    public final Ai f972a;

    public RunnableC0222ei(Ai ai) {
        this.f972a = ai;
    }

    @Override
    public final void run() {
        Ai ai = this.f972a;
        Ai.a(ai.f468a, ai.d, ai.e).resumeSession();
    }
}
