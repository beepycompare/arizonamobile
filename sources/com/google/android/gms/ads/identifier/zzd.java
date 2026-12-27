package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import java.util.concurrent.atomic.AtomicLong;
public final class zzd {
    private static volatile zzd zza;
    private static final Object zzc = new Object();
    private final TelemetryLoggingClient zzb;
    private final AtomicLong zzd = new AtomicLong(-1);

    private zzd(Context context, String str) {
        this.zzb = TelemetryLogging.getClient(context, TelemetryLoggingOptions.builder().setApi("ads_identifier:api").build());
    }

    public static zzd zza(Context context) {
        if (zza == null) {
            synchronized (zzc) {
                if (zza == null) {
                    zza = new zzd(context, "ads_identifier:api");
                }
            }
        }
        return zza;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void zzb(int r19, int r20, long r21, long r23, int r25) {
        /*
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            java.util.concurrent.atomic.AtomicLong r0 = r1.zzd     // Catch: java.lang.Throwable -> L7e
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L7e
            long r4 = r0.get()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r6 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L7e
            int r6 = r6.length()     // Catch: java.lang.Throwable -> L7e
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            int r6 = r6 + 14
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r6 = "shouldSendLog "
            r7.append(r6)     // Catch: java.lang.Throwable -> L7e
            r7.append(r4)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r4 = r7.toString()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r5 = "AdvertisingIdClient"
            android.util.Log.i(r5, r4)     // Catch: java.lang.Throwable -> L7e
            long r4 = r0.get()     // Catch: java.lang.Throwable -> L7e
            r6 = -1
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L38
            goto L45
        L38:
            long r4 = r0.get()     // Catch: java.lang.Throwable -> L7e
            long r4 = r2 - r4
            r6 = 1800000(0x1b7740, double:8.89318E-318)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 <= 0) goto L7c
        L45:
            com.google.android.gms.common.internal.TelemetryLoggingClient r0 = r1.zzb     // Catch: java.lang.Throwable -> L7e
            if (r0 != 0) goto L4a
            goto L7c
        L4a:
            com.google.android.gms.common.internal.TelemetryData r4 = new com.google.android.gms.common.internal.TelemetryData     // Catch: java.lang.Throwable -> L7e
            r5 = 1
            com.google.android.gms.common.internal.MethodInvocation[] r5 = new com.google.android.gms.common.internal.MethodInvocation[r5]     // Catch: java.lang.Throwable -> L7e
            com.google.android.gms.common.internal.MethodInvocation r6 = new com.google.android.gms.common.internal.MethodInvocation     // Catch: java.lang.Throwable -> L7e
            r15 = 0
            r16 = 0
            r7 = 35401(0x8a49, float:4.9607E-41)
            r9 = 0
            r14 = 0
            r8 = r20
            r10 = r21
            r12 = r23
            r17 = r25
            r6.<init>(r7, r8, r9, r10, r12, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L7e
            r7 = 0
            r5[r7] = r6     // Catch: java.lang.Throwable -> L7e
            java.util.List r5 = java.util.Arrays.asList(r5)     // Catch: java.lang.Throwable -> L7e
            r4.<init>(r7, r5)     // Catch: java.lang.Throwable -> L7e
            com.google.android.gms.tasks.Task r0 = r0.log(r4)     // Catch: java.lang.Throwable -> L7e
            com.google.android.gms.ads.identifier.zzc r4 = new com.google.android.gms.ads.identifier.zzc     // Catch: java.lang.Throwable -> L7e
            r4.<init>()     // Catch: java.lang.Throwable -> L7e
            r0.addOnFailureListener(r4)     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r18)
            return
        L7c:
            monitor-exit(r18)
            return
        L7e:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> L7e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.identifier.zzd.zzb(int, int, long, long, int):void");
    }

    final void zzc(long j, Exception exc) {
        ConnectionResult connectionResult;
        String message = exc.getMessage();
        String.valueOf(message);
        Log.i("AdvertisingIdClient", "getting error as ".concat(String.valueOf(message)));
        if ((exc instanceof ApiException) && (connectionResult = ((ApiException) exc).getStatus().getConnectionResult()) != null && connectionResult.getErrorCode() == 24) {
            this.zzd.set(j);
        }
    }
}
