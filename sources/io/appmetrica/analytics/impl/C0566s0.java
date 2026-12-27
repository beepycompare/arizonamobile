package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.common.BaseReleaseLogger;
public final class C0566s0 implements InterfaceC0190db {
    public final Context f1193a;
    public final IHandlerExecutor b;
    public final C0648v4 c = new C0648v4();
    public final Handler d = f().getHandler();
    public final C0232f2 e = new C0232f2();
    public final Mb f = new Mb();

    public C0566s0(Context context, C0312i4 c0312i4) {
        this.f1193a = context;
        this.b = c0312i4.a();
        BaseReleaseLogger.init(context);
        f().execute(new Runnable() {
            @Override
            public final void run() {
                C0566s0.e();
            }
        });
        a().a();
        W3.a().onCreate();
    }

    public static final void e() {
        ImportantLogger.INSTANCE.info("AppMetrica", "Initializing of AppMetrica, " + StringUtils.capitalize("release") + " type, Version 8.2.0, API Level " + AppMetrica.getLibraryApiLevel() + ", Dated 14.05.2026.", new Object[0]);
    }

    @Override
    public final C0648v4 a() {
        return this.c;
    }

    @Override
    public final Handler b() {
        return this.d;
    }

    @Override
    public final C0232f2 c() {
        return this.e;
    }

    @Override
    public final Mb d() {
        return this.f;
    }

    public final IHandlerExecutor f() {
        return this.b;
    }

    @Override
    public final ICommonExecutor getDefaultExecutor() {
        return this.b;
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void a(io.appmetrica.analytics.AppMetricaConfig r3, io.appmetrica.analytics.impl.InterfaceC0551rb r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = io.appmetrica.analytics.impl.A0.g     // Catch: java.lang.Throwable -> L52
            if (r0 != 0) goto L50
            if (r3 == 0) goto L1c
            java.lang.Boolean r0 = r3.crashReporting     // Catch: java.lang.Throwable -> L52
            if (r0 != 0) goto Ld
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L52
        Ld:
            if (r0 == 0) goto L1c
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L16
            goto L1c
        L16:
            io.appmetrica.analytics.impl.Mb r4 = r2.f     // Catch: java.lang.Throwable -> L52
            r4.a()     // Catch: java.lang.Throwable -> L52
            goto L2f
        L1c:
            io.appmetrica.analytics.impl.Mb r0 = r2.f     // Catch: java.lang.Throwable -> L52
            r0.c()     // Catch: java.lang.Throwable -> L52
            io.appmetrica.analytics.impl.Mb r0 = r2.f     // Catch: java.lang.Throwable -> L52
            r0.b()     // Catch: java.lang.Throwable -> L52
            if (r3 == 0) goto L2f
            io.appmetrica.analytics.impl.Mb r0 = r2.f     // Catch: java.lang.Throwable -> L52
            android.content.Context r1 = r2.f1193a     // Catch: java.lang.Throwable -> L52
            r0.a(r1, r3, r4)     // Catch: java.lang.Throwable -> L52
        L2f:
            if (r3 == 0) goto L46
            java.lang.Boolean r4 = r3.appOpenTrackingEnabled     // Catch: java.lang.Throwable -> L52
            if (r4 != 0) goto L37
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L52
        L37:
            if (r4 == 0) goto L46
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L52
            if (r4 == 0) goto L40
            goto L46
        L40:
            io.appmetrica.analytics.impl.f2 r4 = r2.e     // Catch: java.lang.Throwable -> L52
            r4.c()     // Catch: java.lang.Throwable -> L52
            goto L4b
        L46:
            io.appmetrica.analytics.impl.f2 r4 = r2.e     // Catch: java.lang.Throwable -> L52
            r4.b()     // Catch: java.lang.Throwable -> L52
        L4b:
            if (r3 == 0) goto L50
            r3 = 1
            io.appmetrica.analytics.impl.A0.g = r3     // Catch: java.lang.Throwable -> L52
        L50:
            monitor-exit(r2)
            return
        L52:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L52
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0566s0.a(io.appmetrica.analytics.AppMetricaConfig, io.appmetrica.analytics.impl.rb):void");
    }
}
