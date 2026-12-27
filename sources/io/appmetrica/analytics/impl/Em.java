package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.Set;
import kotlin.collections.SetsKt;
public abstract class Em {
    public static final Set f539a = SetsKt.setOf((Object[]) new String[]{"appmetrica_clids", StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH, StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_get_ad_url", "appmetrica_report_ad_url", StartupParamsCallback.APPMETRICA_UUID});
    public static final SystemTimeProvider b = new SystemTimeProvider();
    public static final T3 c = new T3();

    public static final boolean a(String str) {
        return !(str == null || str.length() == 0);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(io.appmetrica.analytics.impl.Hm r5, java.util.Collection r6, java.util.Map r7, kotlin.jvm.functions.Function0 r8) {
        /*
            r0 = 1
            if (r6 == 0) goto Lb0
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto Lb
            goto Lb0
        Lb:
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L13
            goto Lb0
        L13:
            java.util.Iterator r6 = r6.iterator()
        L17:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto Lb0
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            int r2 = r1.hashCode()
            switch(r2) {
                case -1367801046: goto L86;
                case 155670667: goto L76;
                case 299713912: goto L66;
                case 530949152: goto L4d;
                case 703740463: goto L3d;
                case 1117383061: goto L2c;
                default: goto L2a;
            }
        L2a:
            goto L98
        L2c:
            java.lang.String r2 = "appmetrica_device_id"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L36
            goto L98
        L36:
            java.lang.String r1 = r5.f589a
            boolean r1 = a(r1)
            goto L95
        L3d:
            java.lang.String r2 = "appmetrica_report_ad_url"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L46
            goto L98
        L46:
            java.lang.String r1 = r5.j
            boolean r1 = a(r1)
            goto L95
        L4d:
            java.lang.String r2 = "appmetrica_clids"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L56
            goto L98
        L56:
            io.appmetrica.analytics.impl.T3 r1 = io.appmetrica.analytics.impl.Em.c
            java.lang.Object r2 = r8.invoke()
            io.appmetrica.analytics.impl.Q3 r2 = (io.appmetrica.analytics.impl.Q3) r2
            r1.getClass()
            boolean r1 = io.appmetrica.analytics.impl.T3.a(r7, r5, r2)
            goto L95
        L66:
            java.lang.String r2 = "appmetrica_device_id_hash"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6f
            goto L98
        L6f:
            java.lang.String r1 = r5.b
            boolean r1 = a(r1)
            goto L95
        L76:
            java.lang.String r2 = "appmetrica_get_ad_url"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7f
            goto L98
        L7f:
            java.lang.String r1 = r5.i
            boolean r1 = a(r1)
            goto L95
        L86:
            java.lang.String r2 = "appmetrica_uuid"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L8f
            goto L98
        L8f:
            java.lang.String r1 = r5.d
            boolean r1 = a(r1)
        L95:
            if (r1 != 0) goto L17
            goto Lae
        L98:
            boolean r1 = r5.w
            if (r1 != 0) goto Lae
            long r1 = r5.o
            io.appmetrica.analytics.impl.en r3 = r5.z
            int r3 = r3.f976a
            long r3 = (long) r3
            long r1 = r1 + r3
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r3 = io.appmetrica.analytics.impl.Em.b
            long r3 = r3.currentTimeSeconds()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 <= 0) goto L17
        Lae:
            r5 = 0
            return r5
        Lb0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Em.a(io.appmetrica.analytics.impl.Hm, java.util.Collection, java.util.Map, kotlin.jvm.functions.Function0):boolean");
    }
}
