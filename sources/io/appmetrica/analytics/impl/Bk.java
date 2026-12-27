package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleConfig;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
public final class Bk implements ServiceComponentModuleConfig {
    public final F4 f487a;

    public Bk(F4 f4) {
        this.f487a = f4;
    }

    @Override
    public final boolean isRevenueAutoTrackingEnabled() {
        return ((Boolean) WrapUtils.getOrDefault(this.f487a.m, Boolean.TRUE)).booleanValue();
    }
}
