package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientExecutorProvider;
public final class C0553rd implements ModuleClientExecutorProvider {
    @Override
    public final IHandlerExecutor getDefaultExecutor() {
        return C0570s4.l().c.a();
    }
}
