package io.appmetrica.analytics.impl;
public final class RunnableC0490p1 implements Runnable {
    public final String f1147a;
    public final C0645v1 b;

    public RunnableC0490p1(C0645v1 c0645v1, String str) {
        this.b = c0645v1;
        this.f1147a = str;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).reportEvent(this.f1147a);
    }
}
