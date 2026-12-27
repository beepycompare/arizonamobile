package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class M1 extends SafeRunnable {
    public final Bundle f660a;
    public final N1 b;

    public M1(N1 n1, Bundle bundle) {
        this.b = n1;
        this.f660a = bundle;
    }

    @Override
    public final void runSafety() {
        this.b.b.pauseUserSession(this.f660a);
    }
}
