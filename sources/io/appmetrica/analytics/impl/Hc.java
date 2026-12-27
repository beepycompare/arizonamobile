package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
public final class Hc extends AbstractC0772zo {
    public final AppMetricaConfig b;

    public Hc(InterfaceC0551rb interfaceC0551rb, AppMetricaConfig appMetricaConfig) {
        super(interfaceC0551rb);
        String str = appMetricaConfig.apiKey;
        this.b = appMetricaConfig;
    }

    public final InterfaceC0603tb a() {
        return this.f1327a.a().a(this.b);
    }
}
