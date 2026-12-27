package io.appmetrica.analytics.impl;
public final class RunnableC0619u1 implements Runnable {
    public final Throwable f1229a;
    public final C0645v1 b;

    public RunnableC0619u1(C0645v1 c0645v1, Throwable th) {
        this.b = c0645v1;
        this.f1229a = th;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).reportUnhandledException(this.f1229a);
    }
}
