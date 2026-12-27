package io.appmetrica.analytics.impl;
public final class T0 implements Runnable {
    public final boolean f776a;
    public final C0645v1 b;

    public T0(C0645v1 c0645v1, boolean z) {
        this.b = c0645v1;
        this.f776a = z;
    }

    @Override
    public final void run() {
        B0 b0 = this.b.f1248a;
        boolean z = this.f776a;
        b0.getClass();
        A0.c().a(z, true);
    }
}
