package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.billing.internal.config.BillingConfig;
import io.appmetrica.analytics.billing.internal.config.RemoteBillingConfig;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import kotlin.jvm.internal.DefaultConstructorMarker;
public final class r implements Converter {
    public final g f278a;

    public r() {
        this(null, 1, null);
    }

    @Override
    public final t fromModel(RemoteBillingConfig remoteBillingConfig) {
        t tVar = new t();
        tVar.f280a = remoteBillingConfig.getEnabled();
        BillingConfig config = remoteBillingConfig.getConfig();
        tVar.b = config != null ? this.f278a.fromModel(config) : null;
        return tVar;
    }

    public r(g gVar) {
        this.f278a = gVar;
    }

    public r(g gVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new g() : gVar);
    }

    @Override
    public final RemoteBillingConfig toModel(t tVar) {
        boolean z = tVar.f280a;
        g gVar = this.f278a;
        s sVar = tVar.b;
        gVar.getClass();
        return new RemoteBillingConfig(z, new BillingConfig(sVar.f279a, sVar.b));
    }
}
