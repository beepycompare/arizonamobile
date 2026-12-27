package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
public final class N0 {
    public final IHandlerExecutor f677a = C0570s4.l().g().a();
    public final B0 b;
    public final C0555rf c;
    public final C0633uf d;

    public N0() {
        B0 b0 = new B0();
        this.b = b0;
        this.c = new C0555rf(b0);
        this.d = new C0633uf();
    }

    public final void a(final PluginErrorDetails pluginErrorDetails) {
        C0555rf c0555rf = this.c;
        c0555rf.f1186a.a(null);
        c0555rf.b.a(pluginErrorDetails);
        C0633uf c0633uf = this.d;
        Intrinsics.checkNotNull(pluginErrorDetails);
        c0633uf.getClass();
        this.f677a.execute(new Runnable() {
            @Override
            public final void run() {
                N0.a(N0.this, pluginErrorDetails);
            }
        });
    }

    public final void a(final PluginErrorDetails pluginErrorDetails, final String str) {
        C0555rf c0555rf = this.c;
        c0555rf.f1186a.a(null);
        c0555rf.b.a(pluginErrorDetails);
        if (c0555rf.d.a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).f786a) {
            C0633uf c0633uf = this.d;
            Intrinsics.checkNotNull(pluginErrorDetails);
            c0633uf.getClass();
            this.f677a.execute(new Runnable() {
                @Override
                public final void run() {
                    N0.a(N0.this, pluginErrorDetails, str);
                }
            });
        }
    }

    public final void a(final String str, final String str2, final PluginErrorDetails pluginErrorDetails) {
        C0555rf c0555rf = this.c;
        c0555rf.f1186a.a(null);
        c0555rf.c.a(str);
        C0633uf c0633uf = this.d;
        Intrinsics.checkNotNull(str);
        c0633uf.getClass();
        this.f677a.execute(new Runnable() {
            @Override
            public final void run() {
                N0.a(N0.this, str, str2, pluginErrorDetails);
            }
        });
    }

    public static final void a(N0 n0, PluginErrorDetails pluginErrorDetails, String str) {
        n0.b.getClass();
        A0 a0 = A0.e;
        Intrinsics.checkNotNull(a0);
        Lc i = a0.f().i();
        Intrinsics.checkNotNull(i);
        i.f649a.getPluginExtension().reportError(pluginErrorDetails, str);
    }

    public static final void a(N0 n0, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        n0.b.getClass();
        A0 a0 = A0.e;
        Intrinsics.checkNotNull(a0);
        Lc i = a0.f().i();
        Intrinsics.checkNotNull(i);
        i.f649a.getPluginExtension().reportError(str, str2, pluginErrorDetails);
    }

    public static final void a(N0 n0, PluginErrorDetails pluginErrorDetails) {
        n0.b.getClass();
        A0 a0 = A0.e;
        Intrinsics.checkNotNull(a0);
        Lc i = a0.f().i();
        Intrinsics.checkNotNull(i);
        i.f649a.getPluginExtension().reportUnhandledException(pluginErrorDetails);
    }
}
