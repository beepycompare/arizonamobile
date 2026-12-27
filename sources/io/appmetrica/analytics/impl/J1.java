package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class J1 extends SafeRunnable {
    public final Intent f610a;
    public final N1 b;

    public J1(N1 n1, Intent intent) {
        this.b = n1;
        this.f610a = intent;
    }

    @Override
    public final void runSafety() {
        this.b.b.b(this.f610a);
    }
}
