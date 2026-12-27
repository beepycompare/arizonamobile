package io.appmetrica.analytics.impl;
public final class RunnableC0567s1 implements Runnable {
    public final String f1194a;
    public final Throwable b;
    public final C0645v1 c;

    public RunnableC0567s1(C0645v1 c0645v1, String str, Throwable th) {
        this.c = c0645v1;
        this.f1194a = str;
        this.b = th;
    }

    @Override
    public final void run() {
        C0645v1.a(this.c).reportError(this.f1194a, this.b);
    }
}
