package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
public final class C0094b implements y {
    public final ServiceContext f423a;

    public C0094b(ServiceContext serviceContext) {
        this.f423a = serviceContext;
    }

    @Override
    public final boolean a() {
        return this.f423a.getActiveNetworkTypeProvider().getNetworkType(this.f423a.getContext()) == NetworkType.CELL;
    }
}
