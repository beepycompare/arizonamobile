package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class H1 extends SafeRunnable {
    public final Intent f577a;
    public final N1 b;

    public H1(N1 n1, Intent intent) {
        this.b = n1;
        this.f577a = intent;
    }

    @Override
    public final void runSafety() {
        this.b.b.a(this.f577a);
    }
}
