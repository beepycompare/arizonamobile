package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class D1 extends SafeRunnable {
    public final Configuration f511a;
    public final N1 b;

    public D1(N1 n1, Configuration configuration) {
        this.b = n1;
        this.f511a = configuration;
    }

    @Override
    public final void runSafety() {
        this.b.b.onConfigurationChanged(this.f511a);
    }
}
