package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;
public final class C0377ki implements Provider {
    public final B0 f1071a;
    public final Context b;
    public final ReporterConfig c;

    public C0377ki(B0 b0, Context context, ReporterConfig reporterConfig) {
        this.f1071a = b0;
        this.b = context;
        this.c = reporterConfig;
    }

    @Override
    public final Object get() {
        B0 b0 = this.f1071a;
        Context context = this.b;
        ReporterConfig reporterConfig = this.c;
        b0.getClass();
        return A0.a(context).f().c(reporterConfig);
    }
}
