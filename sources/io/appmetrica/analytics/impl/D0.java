package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public final class D0 implements Xc {
    public final E0 f510a;
    public final AppMetricaConfig b;
    public final PublicLogger c;

    public D0(E0 e0, AppMetricaConfig appMetricaConfig, PublicLogger publicLogger) {
        this.f510a = e0;
        this.b = appMetricaConfig;
        this.c = publicLogger;
    }

    @Override
    public final Jc a() {
        E0 e0 = this.f510a;
        Di di = e0.g;
        AppMetricaConfig appMetricaConfig = this.b;
        PublicLogger publicLogger = this.c;
        V7 v7 = e0.i;
        return di.b(appMetricaConfig, publicLogger, new C0437n0(v7.j, v7.h));
    }
}
