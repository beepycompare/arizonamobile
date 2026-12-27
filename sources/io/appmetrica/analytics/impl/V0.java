package io.appmetrica.analytics.impl;
public final class V0 implements Runnable {
    public final String f805a;
    public final C0645v1 b;

    public V0(C0645v1 c0645v1, String str) {
        this.b = c0645v1;
        this.f805a = str;
    }

    @Override
    public final void run() {
        B0 b0 = this.b.f1245a;
        String str = this.f805a;
        b0.getClass();
        A0.c().setUserProfileID(str);
    }
}
