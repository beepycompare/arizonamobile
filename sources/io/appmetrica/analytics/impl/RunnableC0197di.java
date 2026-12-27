package io.appmetrica.analytics.impl;
public final class RunnableC0197di implements Runnable {
    public final Throwable f949a;
    public final Ai b;

    public RunnableC0197di(Ai ai, Throwable th) {
        this.b = ai;
        this.f949a = th;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f465a, ai.d, ai.e).reportUnhandledException(this.f949a);
    }
}
