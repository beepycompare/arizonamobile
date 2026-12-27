package io.appmetrica.analytics.impl;
public final class RunnableC0429mi implements Runnable {
    public final boolean f1102a;
    public final Ai b;

    public RunnableC0429mi(Ai ai, boolean z) {
        this.b = ai;
        this.f1102a = z;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f465a, ai.d, ai.e).setDataSendingEnabled(this.f1102a);
    }
}
