package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.ServiceConnection;
public final class C0456nj {
    public final Context f1125a;

    public C0456nj(Context context) {
        this.f1125a = context;
    }

    public static final void a(C0456nj c0456nj, ServiceConnection serviceConnection) {
        c0456nj.getClass();
        try {
            c0456nj.f1125a.unbindService(serviceConnection);
        } catch (Throwable unused) {
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(io.appmetrica.analytics.impl.Dg r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ru.vk.store.sdk.install.referrer.InstallReferrerProvider"
            r1 = 0
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L31
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = "ru.vk.store"
            r2.setPackage(r3)     // Catch: java.lang.Throwable -> L31
            android.content.Context r3 = r6.f1125a     // Catch: java.lang.Throwable -> L31
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: java.lang.Throwable -> L31
            r4 = 0
            java.util.List r2 = r3.queryIntentServices(r2, r4)     // Catch: java.lang.Throwable -> L31
            boolean r3 = r2.isEmpty()     // Catch: java.lang.Throwable -> L31
            if (r3 == 0) goto L1f
            goto L31
        L1f:
            java.lang.Object r2 = kotlin.collections.CollectionsKt.first(r2)     // Catch: java.lang.Throwable -> L31
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2     // Catch: java.lang.Throwable -> L31
            android.content.ComponentName r3 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L31
            android.content.pm.ServiceInfo r2 = r2.serviceInfo     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = r2.packageName     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r2.name     // Catch: java.lang.Throwable -> L31
            r3.<init>(r4, r2)     // Catch: java.lang.Throwable -> L31
            goto L32
        L31:
            r3 = r1
        L32:
            r2 = 2
            if (r3 != 0) goto L40
            io.appmetrica.analytics.impl.Jg r6 = new io.appmetrica.analytics.impl.Jg
            java.lang.String r0 = "RuStore service component not found"
            r6.<init>(r0, r1, r2, r1)
            r7.a(r6)
            return
        L40:
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r0)
            r4.setComponent(r3)
            io.appmetrica.analytics.impl.mj r0 = new io.appmetrica.analytics.impl.mj
            r0.<init>(r6, r7)
            android.content.Context r6 = r6.f1125a     // Catch: java.lang.Throwable -> L6e
            r5 = 1
            boolean r6 = r6.bindService(r4, r0, r5)     // Catch: java.lang.Throwable -> L6e
            if (r6 != 0) goto L6d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "bindService returned false for RuStore service: "
            r6.<init>(r0)
            java.lang.StringBuilder r6 = r6.append(r3)
            java.lang.String r6 = r6.toString()
            io.appmetrica.analytics.impl.Jg r0 = new io.appmetrica.analytics.impl.Jg
            r0.<init>(r6, r1, r2, r1)
            r7.a(r0)
        L6d:
            return
        L6e:
            r6 = move-exception
            io.appmetrica.analytics.impl.Jg r0 = new io.appmetrica.analytics.impl.Jg
            java.lang.String r1 = "Failed to bind RuStore service"
            r0.<init>(r1, r6)
            r7.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0456nj.a(io.appmetrica.analytics.impl.Dg):void");
    }
}
