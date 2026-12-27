package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
public final class C6 {
    public final Qi f493a;
    public final Zh b;

    public C6(C0169cg c0169cg, W8 w8, Qi qi, AppMetricaConfig appMetricaConfig) {
        this.f493a = qi;
        this.b = new Zh(c0169cg, new CounterConfiguration(appMetricaConfig, CounterConfigurationReporterType.CRASH), w8, appMetricaConfig.userProfileID);
    }

    public final Zh a() {
        return this.b;
    }
}
