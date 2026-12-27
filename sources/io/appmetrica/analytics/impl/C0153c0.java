package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class C0153c0 extends SafeRunnable {
    public final C0179d0 f919a;
    public final Context b;

    public C0153c0(C0179d0 c0179d0, Context context) {
        this.f919a = c0179d0;
        this.b = context;
    }

    @Override
    public final void runSafety() {
        C0179d0 c0179d0 = this.f919a;
        Context context = this.b;
        c0179d0.getClass();
        c0179d0.a(context, AppMetricaLibraryAdapterConfig.newConfigBuilder().build());
    }
}
