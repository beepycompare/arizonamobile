package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
public final class F2 implements Runnable {
    public final Context f541a;
    public final Intent b;
    public final G2 c;

    public F2(G2 g2, Context context, Intent intent) {
        this.c = g2;
        this.f541a = context;
        this.b = intent;
    }

    @Override
    public final void run() {
        this.c.f560a.consume(this.f541a, this.b);
    }
}
