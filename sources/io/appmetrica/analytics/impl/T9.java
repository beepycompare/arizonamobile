package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import kotlin.jvm.internal.Intrinsics;
public final class T9 implements Hg {
    public final Hg f781a;
    public final ICommonExecutor b;

    public T9(Hg hg, ICommonExecutor iCommonExecutor) {
        this.f781a = hg;
        this.b = iCommonExecutor;
    }

    @Override
    public final String a() {
        return this.f781a.a();
    }

    @Override
    public final void a(final Dg dg) {
        this.b.execute(new Runnable() {
            @Override
            public final void run() {
                T9.a(T9.this, dg);
            }
        });
    }

    public static final void a(final T9 t9, final Dg dg) {
        final Thread currentThread = Thread.currentThread();
        t9.f781a.a(new Dg() {
            @Override
            public final void a(Lg lg) {
                T9.a(currentThread, dg, t9, lg);
            }
        });
    }

    public static final void a(Thread thread, final Dg dg, T9 t9, final Lg lg) {
        if (Intrinsics.areEqual(Thread.currentThread(), thread)) {
            dg.a(lg);
        } else {
            t9.b.execute(new Runnable() {
                @Override
                public final void run() {
                    T9.a(Dg.this, lg);
                }
            });
        }
    }

    public static final void a(Dg dg, Lg lg) {
        dg.a(lg);
    }
}
