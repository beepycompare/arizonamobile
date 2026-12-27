package io.appmetrica.analytics.impl;
public final class RunnableC0740yi implements Runnable {
    public final String f1302a;
    public final Ai b;

    public RunnableC0740yi(Ai ai, String str) {
        this.b = ai;
        this.f1302a = str;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f465a, ai.d, ai.e).reportEvent(this.f1302a);
    }
}
