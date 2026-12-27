package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.concurrent.TimeUnit;
public final class C0179d0 {
    public final B0 f942a;
    public final Bl b;
    public final C0312i4 c;
    public final long d = TimeUnit.SECONDS.toMillis(10);

    public C0179d0(B0 b0, Bl bl, C0312i4 c0312i4) {
        this.f942a = b0;
        this.b = bl;
        this.c = c0312i4;
    }

    public final synchronized void a(final Context context, final AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        this.f942a.getClass();
        if (B0.a()) {
            return;
        }
        LoggerStorage.getMainPublicOrAnonymousLogger().info("Session autotracking enabled", new Object[0]);
        this.b.a();
        this.f942a.getClass();
        A0 a2 = A0.a(context);
        a2.d.a(null, a2);
        IHandlerExecutor a3 = this.c.a();
        ((U9) a3).b.post(new Runnable() {
            @Override
            public final void run() {
                C0179d0.a(C0179d0.this, context, appMetricaLibraryAdapterConfig);
            }
        });
        this.f942a.getClass();
        B0.b();
    }

    public static final void a(C0179d0 c0179d0, Context context, AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        c0179d0.f942a.getClass();
        A0 a2 = A0.a(context);
        a2.f().a(appMetricaLibraryAdapterConfig);
        C0570s4.l().c.a().execute(new RunnableC0723y1(a2.f454a));
    }
}
