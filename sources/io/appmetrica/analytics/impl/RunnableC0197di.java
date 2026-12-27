package io.appmetrica.analytics.impl;
public final class RunnableC0197di implements Runnable {
    public final Throwable f952a;
    public final Ai b;

    public RunnableC0197di(Ai ai, Throwable th) {
        this.b = ai;
        this.f952a = th;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f468a, ai.d, ai.e).reportUnhandledException(this.f952a);
    }
}
