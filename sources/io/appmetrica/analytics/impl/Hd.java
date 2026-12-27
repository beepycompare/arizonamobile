package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class Hd extends SafeRunnable {
    public final Nd f584a;
    public final AdRevenue b;
    public final boolean c;

    public Hd(Nd nd, AdRevenue adRevenue, boolean z) {
        this.f584a = nd;
        this.b = adRevenue;
        this.c = z;
    }

    @Override
    public final void runSafety() {
        Nd.a(this.f584a).reportAdRevenue(this.b, this.c);
    }
}
