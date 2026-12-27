package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
public final class C0312i4 {
    public final C0286h4 f1035a;
    public volatile U9 b;
    public volatile U9 c;
    public volatile U9 d;

    public C0312i4() {
        this(new C0286h4());
    }

    public final IHandlerExecutor a() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.f1035a.getClass();
                    Eb a2 = U9.a("IAA-CDE");
                    this.b = new U9(a2, a2.getLooper(), new Handler(a2.getLooper()));
                }
            }
        }
        return this.b;
    }

    public final IHandlerExecutor b() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.f1035a.getClass();
                    Eb a2 = U9.a("IAA-CPT");
                    this.d = new U9(a2, a2.getLooper(), new Handler(a2.getLooper()));
                }
            }
        }
        return this.d;
    }

    public final ICommonExecutor c() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.f1035a.getClass();
                    Eb a2 = U9.a("IAA-CRS");
                    this.c = new U9(a2, a2.getLooper(), new Handler(a2.getLooper()));
                }
            }
        }
        return this.c;
    }

    public C0312i4(C0286h4 c0286h4) {
        this.f1035a = c0286h4;
    }
}
