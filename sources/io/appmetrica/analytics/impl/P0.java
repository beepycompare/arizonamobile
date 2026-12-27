package io.appmetrica.analytics.impl;
public final class P0 implements Runnable {
    public final String f717a;
    public final C0645v1 b;

    public P0(C0645v1 c0645v1, String str) {
        this.b = c0645v1;
        this.f717a = str;
    }

    @Override
    public final void run() {
        this.b.c().b.a(this.f717a, false);
    }
}
