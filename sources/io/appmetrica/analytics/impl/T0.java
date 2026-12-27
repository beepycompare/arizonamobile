package io.appmetrica.analytics.impl;
public final class T0 implements Runnable {
    public final boolean f773a;
    public final C0645v1 b;

    public T0(C0645v1 c0645v1, boolean z) {
        this.b = c0645v1;
        this.f773a = z;
    }

    @Override
    public final void run() {
        B0 b0 = this.b.f1245a;
        boolean z = this.f773a;
        b0.getClass();
        A0.c().a(z, true);
    }
}
