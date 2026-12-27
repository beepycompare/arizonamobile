package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class Hd extends SafeRunnable {
    public final Nd f581a;
    public final AdRevenue b;
    public final boolean c;

    public Hd(Nd nd, AdRevenue adRevenue, boolean z) {
        this.f581a = nd;
        this.b = adRevenue;
        this.c = z;
    }

    @Override
    public final void runSafety() {
        Nd.a(this.f581a).reportAdRevenue(this.b, this.c);
    }
}
