package io.appmetrica.analytics.impl;

import android.content.Context;
public final class E6 {
    public final C0680wa f526a;
    public final C0650v6 b;
    public final Context c;
    public final C0654va d;

    public E6(Context context) {
        this(context, new C0680wa(), new C0650v6(), C0654va.a(context));
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(io.appmetrica.analytics.impl.Ph r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.c
            java.io.File r0 = io.appmetrica.analytics.coreutils.internal.io.FileUtils.getCrashesDirectory(r0)
            io.appmetrica.analytics.impl.v6 r1 = r6.b
            r1.getClass()
            if (r0 != 0) goto Lf
            goto Lb2
        Lf:
            boolean r1 = r0.exists()
            if (r1 == 0) goto L27
            boolean r1 = r0.isDirectory()
            if (r1 == 0) goto L1c
            goto L2d
        L1c:
            boolean r1 = r0.delete()
            if (r1 == 0) goto Lb2
            boolean r1 = r0.mkdir()
            goto L2b
        L27:
            boolean r1 = r0.mkdir()
        L2b:
            if (r1 == 0) goto Lb2
        L2d:
            io.appmetrica.analytics.impl.Zh r1 = r7.e
            io.appmetrica.analytics.impl.cg r1 = r1.f854a
            android.content.ContentValues r2 = r1.f932a
            java.lang.String r3 = "PROCESS_CFG_PROCESS_ID"
            java.lang.Integer r2 = r2.getAsInteger(r3)
            android.content.ContentValues r1 = r1.f932a
            java.lang.String r3 = "PROCESS_CFG_PROCESS_SESSION_ID"
            java.lang.String r1 = r1.getAsString(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = "-"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            io.appmetrica.analytics.impl.va r2 = r6.d
            io.appmetrica.analytics.impl.R9 r2 = r2.b(r1)
            java.util.concurrent.locks.ReentrantLock r3 = r2.f746a     // Catch: java.lang.Throwable -> La6
            r3.lock()     // Catch: java.lang.Throwable -> La6
            io.appmetrica.analytics.impl.ua r3 = r2.b     // Catch: java.lang.Throwable -> La6
            r3.a()     // Catch: java.lang.Throwable -> La6
            io.appmetrica.analytics.impl.wa r3 = r6.f526a     // Catch: java.lang.Throwable -> La6
            r3.getClass()     // Catch: java.lang.Throwable -> La6
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> La6
            r3.<init>(r0, r1)     // Catch: java.lang.Throwable -> La6
            java.io.PrintWriter r0 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> La6
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> La6
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> La6
            r5.<init>(r3)     // Catch: java.lang.Throwable -> La6
            r4.<init>(r5)     // Catch: java.lang.Throwable -> La6
            r0.<init>(r4)     // Catch: java.lang.Throwable -> La6
            io.appmetrica.analytics.impl.Lb r3 = new io.appmetrica.analytics.impl.Lb     // Catch: java.lang.Throwable -> La7
            io.appmetrica.analytics.impl.f6 r4 = r7.f722a     // Catch: java.lang.Throwable -> La7
            io.appmetrica.analytics.impl.Zh r5 = r7.e     // Catch: java.lang.Throwable -> La7
            java.util.HashMap r7 = r7.d     // Catch: java.lang.Throwable -> La7
            r3.<init>(r4, r5, r7)     // Catch: java.lang.Throwable -> La7
            java.lang.String r7 = r3.l()     // Catch: java.lang.Throwable -> La7
            r0.write(r7)     // Catch: java.lang.Throwable -> La7
            io.appmetrica.analytics.impl.Oo.a(r0)
            r2.c()
            io.appmetrica.analytics.impl.va r6 = r6.d
            monitor-enter(r6)
            java.util.HashMap r7 = r6.b     // Catch: java.lang.Throwable -> La3
            r7.remove(r1)     // Catch: java.lang.Throwable -> La3
            monitor-exit(r6)
            return
        La3:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        La6:
            r0 = 0
        La7:
            io.appmetrica.analytics.impl.Oo.a(r0)
            r2.c()
            io.appmetrica.analytics.impl.va r6 = r6.d
            r6.a(r1)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.E6.a(io.appmetrica.analytics.impl.Ph):void");
    }

    public E6(Context context, C0680wa c0680wa, C0650v6 c0650v6, C0654va c0654va) {
        this.c = context;
        this.f526a = c0680wa;
        this.b = c0650v6;
        this.d = c0654va;
    }
}
