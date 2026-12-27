package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceConfiguration;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
public final class Mo implements Mm {
    public final UtilityServiceProvider f678a;

    public Mo(UtilityServiceProvider utilityServiceProvider) {
        this.f678a = utilityServiceProvider;
    }

    @Override
    public final void a(Hm hm) {
        this.f678a.updateConfiguration(new UtilityServiceConfiguration(hm.v, hm.u));
    }
}
