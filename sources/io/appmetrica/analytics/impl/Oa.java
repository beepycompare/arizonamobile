package io.appmetrica.analytics.impl;

import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
public final class Oa implements InstallReferrerStateListener {
    public final InstallReferrerClient f707a;
    public final Dg b;
    public final Pa c;

    public Oa(Pa pa, InstallReferrerClient installReferrerClient, Dg dg) {
        this.c = pa;
        this.f707a = installReferrerClient;
        this.b = dg;
    }

    public static void a(int i) {
        if (i == 3) {
            C0535qk c0535qk = Oj.f713a;
            IllegalStateException illegalStateException = new IllegalStateException("Developer error");
            c0535qk.getClass();
            c0535qk.a(new Pj("Failed to get referrer via Google Play referrer library", illegalStateException));
        } else if (i != 4) {
        } else {
            C0535qk c0535qk2 = Oj.f713a;
            IllegalStateException illegalStateException2 = new IllegalStateException("Permission error");
            c0535qk2.getClass();
            c0535qk2.a(new Pj("Failed to get referrer via Google Play referrer library", illegalStateException2));
        }
    }

    @Override
    public final void onInstallReferrerServiceDisconnected() {
    }

    @Override
    public final void onInstallReferrerSetupFinished(final int i) {
        this.c.f722a.execute(new Runnable() {
            @Override
            public final void run() {
                Oa.a(Oa.this, i);
            }
        });
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(io.appmetrica.analytics.impl.Oa r10, int r11) {
        /*
            java.lang.String r0 = "The connection returned an error code "
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L5f
            r1 = 2
            r2 = 0
            if (r11 == 0) goto L21
            r10.getClass()     // Catch: java.lang.Throwable -> L5f
            a(r11)     // Catch: java.lang.Throwable -> L5f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L5f
            java.lang.StringBuilder r11 = r3.append(r11)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L5f
            io.appmetrica.analytics.impl.Jg r0 = new io.appmetrica.analytics.impl.Jg     // Catch: java.lang.Throwable -> L5f
            r0.<init>(r11, r2, r1, r2)     // Catch: java.lang.Throwable -> L5f
            goto L5a
        L21:
            com.android.installreferrer.api.InstallReferrerClient r11 = r10.f707a     // Catch: java.lang.Throwable -> L5f
            com.android.installreferrer.api.ReferrerDetails r11 = r11.getInstallReferrer()     // Catch: java.lang.Throwable -> L5f
            if (r11 != 0) goto L2a
            goto L4a
        L2a:
            java.lang.String r0 = r11.getInstallReferrer()     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L4a
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L37
            goto L4a
        L37:
            io.appmetrica.analytics.impl.Bg r3 = new io.appmetrica.analytics.impl.Bg     // Catch: java.lang.Throwable -> L5f
            java.lang.String r4 = r11.getInstallReferrer()     // Catch: java.lang.Throwable -> L5f
            long r5 = r11.getReferrerClickTimestampSeconds()     // Catch: java.lang.Throwable -> L5f
            long r7 = r11.getInstallBeginTimestampSeconds()     // Catch: java.lang.Throwable -> L5f
            r9 = 2
            r3.<init>(r4, r5, r7, r9)     // Catch: java.lang.Throwable -> L5f
            goto L4b
        L4a:
            r3 = r2
        L4b:
            if (r3 != 0) goto L55
            java.lang.String r11 = "Referrer is null"
            io.appmetrica.analytics.impl.Jg r0 = new io.appmetrica.analytics.impl.Jg     // Catch: java.lang.Throwable -> L5f
            r0.<init>(r11, r2, r1, r2)     // Catch: java.lang.Throwable -> L5f
            goto L5a
        L55:
            io.appmetrica.analytics.impl.Kg r0 = new io.appmetrica.analytics.impl.Kg     // Catch: java.lang.Throwable -> L5f
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L5f
        L5a:
            java.lang.Object r11 = kotlin.Result.m9987constructorimpl(r0)     // Catch: java.lang.Throwable -> L5f
            goto L6b
        L5f:
            r0 = move-exception
            r11 = r0
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
            java.lang.Object r11 = kotlin.Result.m9987constructorimpl(r11)
        L6b:
            java.lang.Throwable r0 = kotlin.Result.m9990exceptionOrNullimpl(r11)
            if (r0 != 0) goto L72
            goto L86
        L72:
            io.appmetrica.analytics.impl.qk r11 = io.appmetrica.analytics.impl.Oj.f713a
            r11.getClass()
            io.appmetrica.analytics.impl.Pj r1 = new io.appmetrica.analytics.impl.Pj
            java.lang.String r2 = "Failed to get referrer via Google Play referrer library"
            r1.<init>(r2, r0)
            r11.a(r1)
            io.appmetrica.analytics.impl.Jg r11 = new io.appmetrica.analytics.impl.Jg
            r11.<init>(r2, r0)
        L86:
            io.appmetrica.analytics.impl.Lg r11 = (io.appmetrica.analytics.impl.Lg) r11
            com.android.installreferrer.api.InstallReferrerClient r0 = r10.f707a
            r0.endConnection()     // Catch: java.lang.Throwable -> L8d
        L8d:
            io.appmetrica.analytics.impl.Dg r10 = r10.b
            r10.a(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Oa.a(io.appmetrica.analytics.impl.Oa, int):void");
    }
}
