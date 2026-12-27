package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
public final class C0517q2 {
    public final Ic f1164a;
    public final ICommonExecutor b;
    public final long c;
    public boolean d = true;
    public final Runnable e = new Runnable() {
        @Override
        public final void run() {
            C0517q2.a(C0517q2.this);
        }
    };

    public C0517q2(Ic ic, IHandlerExecutor iHandlerExecutor, long j) {
        this.f1164a = ic;
        this.b = iHandlerExecutor;
        this.c = j;
    }

    public static final void a(C0517q2 c0517q2) {
        Jc jc = c0517q2.f1164a.f600a;
        Qi qi = jc.h;
        qi.c.a(jc.b.f857a);
    }
}
