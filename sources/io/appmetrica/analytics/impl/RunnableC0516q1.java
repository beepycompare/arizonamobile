package io.appmetrica.analytics.impl;
public final class RunnableC0516q1 implements Runnable {
    public final String f1160a;
    public final String b;
    public final C0645v1 c;

    public RunnableC0516q1(C0645v1 c0645v1, String str, String str2) {
        this.c = c0645v1;
        this.f1160a = str;
        this.b = str2;
    }

    @Override
    public final void run() {
        C0645v1.a(this.c).reportEvent(this.f1160a, this.b);
    }
}
