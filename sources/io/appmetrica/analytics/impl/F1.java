package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class F1 extends SafeRunnable {
    public final Intent f543a;
    public final int b;
    public final N1 c;

    public F1(N1 n1, Intent intent, int i) {
        this.c = n1;
        this.f543a = intent;
        this.b = i;
    }

    @Override
    public final void runSafety() {
        this.c.b.a(this.f543a, this.b);
    }
}
