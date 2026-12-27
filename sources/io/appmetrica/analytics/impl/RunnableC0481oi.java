package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
public final class RunnableC0481oi implements Runnable {
    public final ReporterConfig f1137a;
    public final Ai b;

    public RunnableC0481oi(Ai ai, ReporterConfig reporterConfig) {
        this.b = ai;
        this.f1137a = reporterConfig;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        ReporterConfig reporterConfig = this.f1137a;
        B0 b0 = ai.f465a;
        Context context = ai.d;
        b0.getClass();
        A0.a(context).f().a(reporterConfig);
    }
}
