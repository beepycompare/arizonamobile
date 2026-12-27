package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class K1 extends SafeRunnable {
    public final int f629a;
    public final Bundle b;
    public final N1 c;

    public K1(N1 n1, int i, Bundle bundle) {
        this.c = n1;
        this.f629a = i;
        this.b = bundle;
    }

    @Override
    public final void runSafety() {
        this.c.b.reportData(this.f629a, this.b);
    }
}
