package io.appmetrica.analytics.impl;
public final class RunnableC0593t1 implements Runnable {
    public final String f1213a;
    public final String b;
    public final Throwable c;
    public final C0645v1 d;

    public RunnableC0593t1(C0645v1 c0645v1, String str, String str2, Throwable th) {
        this.d = c0645v1;
        this.f1213a = str;
        this.b = str2;
        this.c = th;
    }

    @Override
    public final void run() {
        C0645v1.a(this.d).reportError(this.f1213a, this.b, this.c);
    }
}
