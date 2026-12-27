package io.appmetrica.analytics.impl;
public final class Bj {
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.appmetrica.analytics.coreapi.internal.model.ScreenInfo a(android.content.Context r5) {
        /*
            r0 = 30
            r1 = 0
            boolean r0 = io.appmetrica.analytics.coreutils.internal.AndroidUtils.isApiAchieved(r0)     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto Le
            android.view.Display r0 = r5.getDisplay()     // Catch: java.lang.Throwable -> Le
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 != 0) goto L1e
            java.lang.String r0 = "window"
            java.lang.Object r0 = r5.getSystemService(r0)     // Catch: java.lang.Throwable -> L30
            android.view.WindowManager r0 = (android.view.WindowManager) r0     // Catch: java.lang.Throwable -> L30
            android.view.Display r0 = r0.getDefaultDisplay()     // Catch: java.lang.Throwable -> L30
        L1e:
            if (r0 == 0) goto L30
            java.lang.String r2 = "getting display metrics"
            java.lang.String r3 = "Display"
            io.appmetrica.analytics.impl.Aj r4 = new io.appmetrica.analytics.impl.Aj     // Catch: java.lang.Throwable -> L30
            r4.<init>()     // Catch: java.lang.Throwable -> L30
            java.lang.Object r0 = io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils.accessSystemServiceSafely(r0, r2, r3, r4)     // Catch: java.lang.Throwable -> L30
            android.graphics.Point r0 = (android.graphics.Point) r0     // Catch: java.lang.Throwable -> L30
            goto L31
        L30:
            r0 = r1
        L31:
            if (r0 != 0) goto L34
            return r1
        L34:
            int r1 = r0.x
            int r2 = r0.y
            int r1 = java.lang.Math.max(r1, r2)
            int r2 = r0.x
            int r0 = r0.y
            int r0 = java.lang.Math.min(r2, r0)
            android.content.res.Resources r5 = r5.getResources()     // Catch: java.lang.Throwable -> L51
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()     // Catch: java.lang.Throwable -> L51
            int r2 = r5.densityDpi     // Catch: java.lang.Throwable -> L51
            float r5 = r5.density     // Catch: java.lang.Throwable -> L52
            goto L53
        L51:
            r2 = 0
        L52:
            r5 = 0
        L53:
            io.appmetrica.analytics.coreapi.internal.model.ScreenInfo r3 = new io.appmetrica.analytics.coreapi.internal.model.ScreenInfo
            r3.<init>(r1, r0, r2, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Bj.a(android.content.Context):io.appmetrica.analytics.coreapi.internal.model.ScreenInfo");
    }
}
