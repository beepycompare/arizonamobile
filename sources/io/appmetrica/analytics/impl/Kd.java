package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class Kd extends SafeRunnable {
    public final Nd f635a;
    public final boolean b;

    public Kd(Nd nd, boolean z) {
        this.f635a = nd;
        this.b = z;
    }

    @Override
    public final void runSafety() {
        Nd.a(this.f635a).a(this.b, false);
    }
}
