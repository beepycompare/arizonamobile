package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
public final class RunnableC0507pi implements Runnable {
    public final ModuleEvent f1155a;
    public final Ai b;

    public RunnableC0507pi(Ai ai, ModuleEvent moduleEvent) {
        this.b = ai;
        this.f1155a = moduleEvent;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f468a, ai.d, ai.e).reportEvent(this.f1155a);
    }
}
