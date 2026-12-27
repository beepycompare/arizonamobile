package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class E1 extends SafeRunnable {
    public final N1 f526a;

    public E1(N1 n1) {
        this.f526a = n1;
    }

    @Override
    public final void runSafety() {
        synchronized (this.f526a) {
            N1 n1 = this.f526a;
            if (n1.c) {
                n1.b.onCreate();
            }
        }
    }
}
