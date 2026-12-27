package io.appmetrica.analytics.impl;
public final class RunnableC0231f1 implements Runnable {
    public final String f976a;
    public final String b;
    public final C0645v1 c;

    public RunnableC0231f1(C0645v1 c0645v1, String str, String str2) {
        this.c = c0645v1;
        this.f976a = str;
        this.b = str2;
    }

    @Override
    public final void run() {
        C0645v1.a(this.c).b(this.f976a, this.b);
    }
}
