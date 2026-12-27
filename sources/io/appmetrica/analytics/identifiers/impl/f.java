package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import kotlin.jvm.functions.Function1;
public final class f {
    public final e f407a;
    public final Function1 b;
    public final String c;
    public final SafePackageManager d;

    public f(e eVar, Function1 function1, String str, SafePackageManager safePackageManager) {
        this.f407a = eVar;
        this.b = function1;
        this.c = str;
        this.d = safePackageManager;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.content.Context r5) {
        /*
            r4 = this;
            io.appmetrica.analytics.identifiers.impl.e r0 = r4.f407a
            android.content.Intent r0 = r0.f406a
            io.appmetrica.analytics.coreutils.internal.services.SafePackageManager r1 = r4.d
            r2 = 0
            android.content.pm.ResolveInfo r0 = r1.resolveService(r5, r0, r2)
            if (r0 == 0) goto L5b
            io.appmetrica.analytics.identifiers.impl.e r0 = r4.f407a     // Catch: java.lang.Throwable -> L34
            android.content.Intent r1 = r0.f406a     // Catch: java.lang.Throwable -> L34
            r2 = 1
            boolean r5 = r5.bindService(r1, r0, r2)     // Catch: java.lang.Throwable -> L34
            if (r5 == 0) goto L34
            io.appmetrica.analytics.identifiers.impl.e r5 = r4.f407a     // Catch: java.lang.Throwable -> L34
            android.os.IBinder r0 = r5.b     // Catch: java.lang.Throwable -> L34
            if (r0 != 0) goto L31
            java.lang.Object r0 = r5.c     // Catch: java.lang.Throwable -> L34
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L34
            android.os.IBinder r1 = r5.b     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L2c
            java.lang.Object r1 = r5.c     // Catch: java.lang.InterruptedException -> L2c java.lang.Throwable -> L2e
            r2 = 3000(0xbb8, double:1.482E-320)
            r1.wait(r2)     // Catch: java.lang.InterruptedException -> L2c java.lang.Throwable -> L2e
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            goto L31
        L2e:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            throw r5     // Catch: java.lang.Throwable -> L34
        L31:
            android.os.IBinder r5 = r5.b     // Catch: java.lang.Throwable -> L34
            goto L35
        L34:
            r5 = 0
        L35:
            if (r5 == 0) goto L3e
            kotlin.jvm.functions.Function1 r4 = r4.b
            java.lang.Object r4 = r4.invoke(r5)
            return r4
        L3e:
            io.appmetrica.analytics.identifiers.impl.g r5 = new io.appmetrica.analytics.identifiers.impl.g
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "could not bind to "
            r0.<init>(r1)
            java.lang.String r4 = r4.c
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = " services"
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L5b:
            io.appmetrica.analytics.identifiers.impl.l r5 = new io.appmetrica.analytics.identifiers.impl.l
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "could not resolve "
            r0.<init>(r1)
            java.lang.String r4 = r4.c
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = " services"
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.identifiers.impl.f.a(android.content.Context):java.lang.Object");
    }

    public final void b(Context context) {
        try {
            this.f407a.a(context);
        } catch (Throwable unused) {
        }
    }

    public f(Intent intent, Function1 function1, String str) {
        this(new e(intent, str), function1, str, new SafePackageManager());
    }
}
