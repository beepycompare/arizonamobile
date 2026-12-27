package io.appmetrica.analytics.adrevenue.ironsource.v9.internal;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueCollector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class a implements AdRevenueCollector {
    public final IronSourceV9ClientModuleEntryPoint f239a;

    public a(IronSourceV9ClientModuleEntryPoint ironSourceV9ClientModuleEntryPoint) {
        this.f239a = ironSourceV9ClientModuleEntryPoint;
    }

    @Override
    public final boolean getEnabled() {
        AtomicBoolean atomicBoolean;
        atomicBoolean = this.f239a.b;
        return atomicBoolean.get();
    }

    @Override
    public final String getSourceIdentifier() {
        return "ironsource";
    }
}
