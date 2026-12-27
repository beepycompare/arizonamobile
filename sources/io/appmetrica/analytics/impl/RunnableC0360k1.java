package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;
public final class RunnableC0360k1 implements Runnable {
    public final Context f1067a;
    public final StartupParamsCallback b;
    public final List c;
    public final C0645v1 d;

    public RunnableC0360k1(C0645v1 c0645v1, Context context, StartupParamsCallback startupParamsCallback, List list) {
        this.d = c0645v1;
        this.f1067a = context;
        this.b = startupParamsCallback;
        this.c = list;
    }

    @Override
    public final void run() {
        B0 b0 = this.d.f1248a;
        Context applicationContext = this.f1067a.getApplicationContext();
        b0.getClass();
        A0 a2 = A0.a(applicationContext);
        a2.f().a(this.b, this.c);
    }
}
