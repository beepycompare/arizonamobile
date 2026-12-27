package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
public final class C0094b implements y {
    public final ServiceContext f426a;

    public C0094b(ServiceContext serviceContext) {
        this.f426a = serviceContext;
    }

    @Override
    public final boolean a() {
        return this.f426a.getActiveNetworkTypeProvider().getNetworkType(this.f426a.getContext()) == NetworkType.CELL;
    }
}
