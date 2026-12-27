package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleConfig;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
public final class Bk implements ServiceComponentModuleConfig {
    public final F4 f484a;

    public Bk(F4 f4) {
        this.f484a = f4;
    }

    @Override
    public final boolean isRevenueAutoTrackingEnabled() {
        return ((Boolean) WrapUtils.getOrDefault(this.f484a.m, Boolean.TRUE)).booleanValue();
    }
}
