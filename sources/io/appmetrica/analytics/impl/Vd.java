package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.internal.IdentifiersResult;
public final class Vd {
    public final Context f816a;
    public final InterfaceC0422mb b;
    public final R9 c;
    public final C0142bf d;
    public final So e;
    public volatile IdentifiersResult f;

    public Vd(Context context, InterfaceC0422mb interfaceC0422mb) {
        this(context, interfaceC0422mb, Wd.a(context), new C0142bf(context), new So());
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.internal.IdentifiersResult a() {
        /*
            r5 = this;
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r5.f
            if (r0 == 0) goto L18
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r1 = r0.status
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK
            if (r1 != r2) goto L18
            io.appmetrica.analytics.impl.So r1 = r5.e
            java.lang.String r2 = r0.id
            r1.getClass()
            boolean r1 = io.appmetrica.analytics.impl.So.a(r2)
            if (r1 == 0) goto L18
            return r0
        L18:
            r1 = 0
            io.appmetrica.analytics.impl.R9 r2 = r5.c     // Catch: java.lang.Throwable -> L7a
            java.util.concurrent.locks.ReentrantLock r3 = r2.f749a     // Catch: java.lang.Throwable -> L7a
            r3.lock()     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.impl.ua r2 = r2.b     // Catch: java.lang.Throwable -> L7a
            r2.a()     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r5.f     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L3d
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = r0.status     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r3 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK     // Catch: java.lang.Throwable -> L7a
            if (r2 != r3) goto L3d
            io.appmetrica.analytics.impl.So r2 = r5.e     // Catch: java.lang.Throwable -> L7a
            java.lang.String r3 = r0.id     // Catch: java.lang.Throwable -> L7a
            r2.getClass()     // Catch: java.lang.Throwable -> L7a
            boolean r2 = io.appmetrica.analytics.impl.So.a(r3)     // Catch: java.lang.Throwable -> L7a
            if (r2 == 0) goto L3d
            goto L7a
        L3d:
            io.appmetrica.analytics.impl.bf r2 = r5.d     // Catch: java.lang.Throwable -> L7a
            android.content.Context r2 = r2.f915a     // Catch: java.lang.Throwable -> L7a
            java.lang.String r3 = "uuid.dat"
            java.io.File r2 = io.appmetrica.analytics.coreutils.internal.io.FileUtils.getFileFromSdkStorage(r2, r3)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = io.appmetrica.analytics.impl.AbstractC0396lb.a(r2)     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.impl.So r3 = r5.e     // Catch: java.lang.Throwable -> L7a
            r3.getClass()     // Catch: java.lang.Throwable -> L7a
            boolean r3 = io.appmetrica.analytics.impl.So.a(r2)     // Catch: java.lang.Throwable -> L7a
            if (r3 != 0) goto L65
            io.appmetrica.analytics.impl.mb r2 = r5.b     // Catch: java.lang.Throwable -> L7a
            android.content.Context r3 = r5.f816a     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = r2.a(r3)     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.impl.bf r3 = r5.d     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = r3.a(r2)     // Catch: java.lang.Throwable -> L7a
        L65:
            io.appmetrica.analytics.impl.So r3 = r5.e     // Catch: java.lang.Throwable -> L7a
            r3.getClass()     // Catch: java.lang.Throwable -> L7a
            boolean r3 = io.appmetrica.analytics.impl.So.a(r2)     // Catch: java.lang.Throwable -> L7a
            if (r3 == 0) goto L7a
            io.appmetrica.analytics.internal.IdentifiersResult r3 = new io.appmetrica.analytics.internal.IdentifiersResult     // Catch: java.lang.Throwable -> L7a
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r4 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.OK     // Catch: java.lang.Throwable -> L7a
            r3.<init>(r2, r4, r1)     // Catch: java.lang.Throwable -> L7a
            r5.f = r3     // Catch: java.lang.Throwable -> L79
        L79:
            r0 = r3
        L7a:
            io.appmetrica.analytics.impl.R9 r5 = r5.c
            io.appmetrica.analytics.impl.ua r2 = r5.b
            r2.b()
            java.util.concurrent.locks.ReentrantLock r5 = r5.f749a
            r5.unlock()
            if (r0 == 0) goto L89
            goto L92
        L89:
            io.appmetrica.analytics.internal.IdentifiersResult r0 = new io.appmetrica.analytics.internal.IdentifiersResult
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r5 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.UNKNOWN
            java.lang.String r2 = "Uuid must be obtained via async API AppMetrica#requestStartupParams(Context, StartupParamsCallback, List<String>)"
            r0.<init>(r1, r5, r2)
        L92:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Vd.a():io.appmetrica.analytics.internal.IdentifiersResult");
    }

    public Vd(Context context, InterfaceC0422mb interfaceC0422mb, R9 r9, C0142bf c0142bf, So so) {
        this.f816a = context;
        this.b = interfaceC0422mb;
        this.c = r9;
        this.d = c0142bf;
        this.e = so;
        try {
            r9.a();
            c0142bf.a();
            r9.b();
        } catch (Throwable unused) {
            this.c.b();
        }
    }
}
