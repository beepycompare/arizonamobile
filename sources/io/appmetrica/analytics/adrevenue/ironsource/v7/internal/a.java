package io.appmetrica.analytics.adrevenue.ironsource.v7.internal;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueCollector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class a implements AdRevenueCollector {
    public final IronSourceClientModuleEntryPoint f236a;

    public a(IronSourceClientModuleEntryPoint ironSourceClientModuleEntryPoint) {
        this.f236a = ironSourceClientModuleEntryPoint;
    }

    @Override
    public final boolean getEnabled() {
        AtomicBoolean atomicBoolean;
        atomicBoolean = this.f236a.b;
        return atomicBoolean.get();
    }

    @Override
    public final String getSourceIdentifier() {
        return "ironsource";
    }
}
