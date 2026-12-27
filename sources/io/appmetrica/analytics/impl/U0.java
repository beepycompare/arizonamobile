package io.appmetrica.analytics.impl;
public final class U0 implements Runnable {
    public final boolean f791a;
    public final C0645v1 b;

    public U0(C0645v1 c0645v1, boolean z) {
        this.b = c0645v1;
        this.f791a = z;
    }

    @Override
    public final void run() {
        B0 b0 = this.b.f1248a;
        boolean z = this.f791a;
        b0.getClass();
        A0.c().setDataSendingEnabled(z);
    }
}
