package io.appmetrica.analytics.impl;
public final class RunnableC0257g1 implements Runnable {
    public final String f996a;
    public final C0645v1 b;

    public RunnableC0257g1(C0645v1 c0645v1, String str) {
        this.b = c0645v1;
        this.f996a = str;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).b(this.f996a);
    }
}
