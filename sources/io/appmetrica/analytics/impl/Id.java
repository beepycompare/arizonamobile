package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class Id extends SafeRunnable {
    public final Nd f601a;
    public final ModuleEvent b;

    public Id(Nd nd, ModuleEvent moduleEvent) {
        this.f601a = nd;
        this.b = moduleEvent;
    }

    @Override
    public final void runSafety() {
        Nd.a(this.f601a).reportEvent(this.b);
    }
}
