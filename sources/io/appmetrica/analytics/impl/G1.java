package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class G1 extends SafeRunnable {
    public final Intent f559a;
    public final int b;
    public final int c;
    public final N1 d;

    public G1(N1 n1, Intent intent, int i, int i2) {
        this.d = n1;
        this.f559a = intent;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void runSafety() {
        this.d.b.a(this.f559a, this.b, this.c);
    }
}
