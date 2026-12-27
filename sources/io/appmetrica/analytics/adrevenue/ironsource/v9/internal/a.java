package io.appmetrica.analytics.adrevenue.ironsource.v9.internal;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueCollector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class a implements AdRevenueCollector {
    public final IronSourceV9ClientModuleEntryPoint f242a;

    public a(IronSourceV9ClientModuleEntryPoint ironSourceV9ClientModuleEntryPoint) {
        this.f242a = ironSourceV9ClientModuleEntryPoint;
    }

    @Override
    public final boolean getEnabled() {
        AtomicBoolean atomicBoolean;
        atomicBoolean = this.f242a.b;
        return atomicBoolean.get();
    }

    @Override
    public final String getSourceIdentifier() {
        return "ironsource";
    }
}
