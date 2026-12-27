package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;
public final class C0428mh extends AbstractC0299hh {
    public final SafePackageManager b;

    public C0428mh(C0442n5 c0442n5) {
        this(c0442n5, new SafePackageManager());
    }

    @Override
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(io.appmetrica.analytics.impl.C0236f6 r9) {
        /*
            r8 = this;
            io.appmetrica.analytics.impl.n5 r0 = r8.f1021a
            io.appmetrica.analytics.impl.ap r1 = r0.t
            boolean r1 = r1.c()
            r2 = 0
            if (r1 == 0) goto Lc1
            boolean r1 = r0.y()
            if (r1 == 0) goto Lc1
            io.appmetrica.analytics.impl.wf r1 = r0.c
            io.appmetrica.analytics.impl.n5 r3 = r8.f1021a
            io.appmetrica.analytics.impl.wf r3 = r3.c
            java.lang.String r3 = r3.e()
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 == 0) goto L22
            goto L42
        L22:
            java.util.HashSet r4 = new java.util.HashSet     // Catch: java.lang.Throwable -> L42
            r4.<init>()     // Catch: java.lang.Throwable -> L42
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L42
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L42
            r3 = r2
        L2d:
            int r6 = r5.length()     // Catch: java.lang.Throwable -> L42
            if (r3 >= r6) goto L43
            io.appmetrica.analytics.impl.ma r6 = new io.appmetrica.analytics.impl.ma     // Catch: java.lang.Throwable -> L42
            org.json.JSONObject r7 = r5.getJSONObject(r3)     // Catch: java.lang.Throwable -> L42
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L42
            r4.add(r6)     // Catch: java.lang.Throwable -> L42
            int r3 = r3 + 1
            goto L2d
        L42:
            r4 = 0
        L43:
            java.util.ArrayList r8 = r8.b()     // Catch: java.lang.Throwable -> Lc1
            boolean r3 = io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils.areCollectionsEqual(r4, r8)     // Catch: java.lang.Throwable -> Lc1
            if (r3 == 0) goto L51
            r0.v()     // Catch: java.lang.Throwable -> Lc1
            goto Lc1
        L51:
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Lc1
            r3.<init>()     // Catch: java.lang.Throwable -> Lc1
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Lc1
        L5a:
            boolean r4 = r8.hasNext()     // Catch: java.lang.Throwable -> Lc1
            if (r4 == 0) goto L8d
            java.lang.Object r4 = r8.next()     // Catch: java.lang.Throwable -> Lc1
            io.appmetrica.analytics.impl.ma r4 = (io.appmetrica.analytics.impl.C0421ma) r4     // Catch: java.lang.Throwable -> Lc1
            r4.getClass()     // Catch: java.lang.Throwable -> Lc1
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lc1
            r5.<init>()     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r6 = "name"
            java.lang.String r7 = r4.f1098a     // Catch: java.lang.Throwable -> Lc1
            org.json.JSONObject r5 = r5.put(r6, r7)     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r6 = "required"
            boolean r7 = r4.c     // Catch: java.lang.Throwable -> Lc1
            org.json.JSONObject r5 = r5.put(r6, r7)     // Catch: java.lang.Throwable -> Lc1
            int r4 = r4.b     // Catch: java.lang.Throwable -> Lc1
            r6 = -1
            if (r4 == r6) goto L89
            java.lang.String r6 = "version"
            r5.put(r6, r4)     // Catch: java.lang.Throwable -> Lc1
        L89:
            r3.put(r5)     // Catch: java.lang.Throwable -> Lc1
            goto L5a
        L8d:
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lc1
            r8.<init>()     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r4 = "features"
            org.json.JSONObject r8 = r8.put(r4, r3)     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> Lc1
            io.appmetrica.analytics.impl.f6 r8 = io.appmetrica.analytics.impl.C0236f6.a(r9, r8)     // Catch: java.lang.Throwable -> Lc1
            io.appmetrica.analytics.impl.E9 r9 = r0.n     // Catch: java.lang.Throwable -> Lc1
            io.appmetrica.analytics.impl.vl r0 = r9.c     // Catch: java.lang.Throwable -> Lc1
            io.appmetrica.analytics.impl.fl r0 = r0.b(r8)     // Catch: java.lang.Throwable -> Lc1
            long r4 = r8.i     // Catch: java.lang.Throwable -> Lc1
            io.appmetrica.analytics.impl.yl r0 = io.appmetrica.analytics.impl.C0665vl.a(r0, r4)     // Catch: java.lang.Throwable -> Lc1
            r9.a(r8, r0)     // Catch: java.lang.Throwable -> Lc1
            int r8 = r9.j     // Catch: java.lang.Throwable -> Lc1
            r9.l = r8     // Catch: java.lang.Throwable -> Lc1
            io.appmetrica.analytics.impl.wf r9 = r9.f529a     // Catch: java.lang.Throwable -> Lc1
            r9.a(r8)     // Catch: java.lang.Throwable -> Lc1
            java.lang.String r8 = r3.toString()     // Catch: java.lang.Throwable -> Lc1
            r1.i(r8)     // Catch: java.lang.Throwable -> Lc1
        Lc1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0428mh.a(io.appmetrica.analytics.impl.f6):boolean");
    }

    public final ArrayList b() {
        AbstractC0395la c0369ka;
        FeatureInfo[] featureInfoArr;
        try {
            C0442n5 c0442n5 = this.f1021a;
            SafePackageManager safePackageManager = this.b;
            Context context = c0442n5.f1113a;
            PackageInfo packageInfo = safePackageManager.getPackageInfo(context, context.getPackageName(), 16384);
            ArrayList arrayList = new ArrayList();
            if (AndroidUtils.isApiAchieved(24)) {
                c0369ka = new C0343ja();
            } else {
                c0369ka = new C0369ka();
            }
            if (packageInfo != null && (featureInfoArr = packageInfo.reqFeatures) != null) {
                for (FeatureInfo featureInfo : featureInfoArr) {
                    arrayList.add(c0369ka.a(featureInfo));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    public C0428mh(C0442n5 c0442n5, SafePackageManager safePackageManager) {
        super(c0442n5);
        this.b = safePackageManager;
    }
}
