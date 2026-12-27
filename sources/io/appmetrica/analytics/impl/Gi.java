package io.appmetrica.analytics.impl;

import android.content.Context;
public final class Gi implements Runnable {
    public final Context f570a;
    public final Ii b;

    public Gi(Ii ii, Context context) {
        this.b = ii;
        this.f570a = context;
    }

    @Override
    public final void run() {
        B0 b0 = this.b.b;
        Context context = this.f570a;
        b0.getClass();
        A0.a(context);
    }
}
