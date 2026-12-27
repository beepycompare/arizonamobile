package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
public final class Cd {
    public final Executor f502a;
    public final Zl b;
    public final String c;
    public final SystemTimeProvider d;

    public Cd(IHandlerExecutor iHandlerExecutor, Yd yd, String str, SystemTimeProvider systemTimeProvider) {
        this.f502a = iHandlerExecutor;
        this.b = yd;
        this.c = str;
        this.d = systemTimeProvider;
    }

    public static final void a(Cd cd, List list) {
        C0535qk c0535qk = Oj.f713a;
        Ed ed = new Ed(cd.b, cd.c, cd.d, list);
        c0535qk.getClass();
        c0535qk.a(new C0224ek(ed));
    }

    public final void a(final ArrayList arrayList) {
        this.f502a.execute(new Runnable() {
            @Override
            public final void run() {
                Cd.a(Cd.this, arrayList);
            }
        });
    }
}
