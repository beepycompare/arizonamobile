package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
public final class Ei implements InterfaceC0526qb {
    @Override
    public final InterfaceC0526qb a() {
        return this;
    }

    @Override
    public final void a(ReporterConfig reporterConfig) {
    }

    @Override
    public final InterfaceC0370kb b(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, C0437n0 c0437n0) {
        return new Yc();
    }

    @Override
    public final InterfaceC0500pb b(ReporterConfig reporterConfig) {
        return new Bi();
    }

    @Override
    public final InterfaceC0370kb a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, C0437n0 c0437n0) {
        return new Yc();
    }

    @Override
    public final InterfaceC0603tb a(AppMetricaConfig appMetricaConfig) {
        return new Bi();
    }
}
