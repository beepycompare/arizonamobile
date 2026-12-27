package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.billing.internal.config.BillingConfig;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
public final class g implements Converter {
    @Override
    public final s fromModel(BillingConfig billingConfig) {
        s sVar = new s();
        sVar.f276a = billingConfig.getSendFrequencySeconds();
        sVar.b = billingConfig.getFirstCollectingInappMaxAgeSeconds();
        return sVar;
    }

    @Override
    public final Object toModel(Object obj) {
        s sVar = (s) obj;
        return new BillingConfig(sVar.f276a, sVar.b);
    }

    public final BillingConfig a(s sVar) {
        return new BillingConfig(sVar.f276a, sVar.b);
    }
}
