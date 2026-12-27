package io.appmetrica.analytics.impl;

import android.content.Context;
public final class Gi implements Runnable {
    public final Context f567a;
    public final Ii b;

    public Gi(Ii ii, Context context) {
        this.b = ii;
        this.f567a = context;
    }

    @Override
    public final void run() {
        B0 b0 = this.b.b;
        Context context = this.f567a;
        b0.getClass();
        A0.a(context);
    }
}
