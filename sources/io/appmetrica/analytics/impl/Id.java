package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class Id extends SafeRunnable {
    public final Nd f598a;
    public final ModuleEvent b;

    public Id(Nd nd, ModuleEvent moduleEvent) {
        this.f598a = nd;
        this.b = moduleEvent;
    }

    @Override
    public final void runSafety() {
        Nd.a(this.f598a).reportEvent(this.b);
    }
}
