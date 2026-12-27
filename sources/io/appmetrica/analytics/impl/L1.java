package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class L1 extends SafeRunnable {
    public final Bundle f641a;
    public final N1 b;

    public L1(N1 n1, Bundle bundle) {
        this.b = n1;
        this.f641a = bundle;
    }

    @Override
    public final void runSafety() {
        this.b.b.resumeUserSession(this.f641a);
    }
}
