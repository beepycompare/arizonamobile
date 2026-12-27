package io.appmetrica.analytics.impl;
public final class RunnableC0180d1 implements Runnable {
    public final String f940a;
    public final String b;
    public final C0645v1 c;

    public RunnableC0180d1(C0645v1 c0645v1, String str, String str2) {
        this.c = c0645v1;
        this.f940a = str;
        this.b = str2;
    }

    @Override
    public final void run() {
        B0 b0 = this.c.f1245a;
        String str = this.f940a;
        String str2 = this.b;
        b0.getClass();
        A0.c().a(str, str2);
    }
}
