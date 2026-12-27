package io.appmetrica.analytics.adrevenue.ironsource.v7.internal;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueCollector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class a implements AdRevenueCollector {
    public final IronSourceClientModuleEntryPoint f239a;

    public a(IronSourceClientModuleEntryPoint ironSourceClientModuleEntryPoint) {
        this.f239a = ironSourceClientModuleEntryPoint;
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
