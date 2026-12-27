package io.appmetrica.analytics.impl;

import android.app.Activity;
public final class RunnableC0358k implements Runnable {
    public final Activity f1062a;
    public final C0410m b;

    public RunnableC0358k(C0410m c0410m, Activity activity) {
        this.b = c0410m;
        this.f1062a = activity;
    }

    @Override
    public final void run() {
        this.b.a(this.f1062a);
    }
}
