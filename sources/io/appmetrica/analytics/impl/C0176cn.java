package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
public final class C0176cn {
    public final C0202dn f940a;
    public final Object b = new Object();
    public volatile NetworkTask c;

    public C0176cn(C0202dn c0202dn) {
        this.f940a = c0202dn;
    }

    public final Context b() {
        return this.f940a.f957a;
    }

    public final NetworkTask c() {
        NetworkTask networkTask;
        synchronized (this.b) {
            if (g()) {
                networkTask = this.c;
                if (networkTask == null || networkTask.isRemoved()) {
                    networkTask = C0684we.a(this, d());
                    this.c = networkTask;
                }
            } else {
                networkTask = null;
            }
        }
        return networkTask;
    }

    public final Dm d() {
        return (Dm) this.f940a.l.a();
    }

    public final Hm e() {
        Hm hm;
        C0381km c0381km = this.f940a.l;
        synchronized (c0381km) {
            hm = c0381km.c.f909a;
        }
        return hm;
    }

    public final void f() {
        Hm hm;
        C0381km c0381km = this.f940a.l;
        synchronized (c0381km) {
            hm = c0381km.c.f909a;
        }
        Lm lm = hm.c;
        Km a2 = lm.a(lm.m);
        String str = hm.f589a;
        String str2 = hm.b;
        String str3 = this.f940a.m.a().id;
        if (str3 == null || (StringUtils.isNotNullOrEmpty(hm.d) && !Intrinsics.areEqual(str3, hm.d))) {
            Oj.f713a.reportError((str3 == null ? "null_uuid" : "wrong_uuid").concat("_on_service"), "The only true uuid: " + str3 + "; backup uuid: " + hm.d);
        }
        if (str3 == null) {
            str3 = hm.d;
        }
        a2.f640a = str3;
        String str4 = hm.f589a;
        if (str4 == null || str4.length() == 0) {
            str = this.f940a.h.a();
            str2 = "";
        }
        List<String> list = this.f940a.c.e;
        a2.g = (list == null || list.isEmpty()) ? null : null;
        Hm hm2 = new Hm(str, str2, new Lm(a2));
        b(hm2);
        a(hm2);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g() {
        /*
            r8 = this;
            io.appmetrica.analytics.impl.Na r0 = io.appmetrica.analytics.impl.Na.I
            io.appmetrica.analytics.impl.W6 r0 = r0.h()
            boolean r0 = r0.isRestrictedForSdk()
            r1 = 0
            if (r0 == 0) goto Le
            return r1
        Le:
            io.appmetrica.analytics.impl.Hm r0 = r8.e()
            java.util.Set r2 = io.appmetrica.analytics.impl.Em.f539a
            boolean r2 = r0.w
            r3 = 1
            if (r2 != 0) goto L2e
            long r4 = r0.o
            io.appmetrica.analytics.impl.en r2 = r0.z
            int r2 = r2.f976a
            long r6 = (long) r2
            long r4 = r4 + r6
            io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider r2 = io.appmetrica.analytics.impl.Em.b
            long r6 = r2.currentTimeSeconds()
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 <= 0) goto L2c
            goto L2e
        L2c:
            r2 = r1
            goto L2f
        L2e:
            r2 = r3
        L2f:
            if (r2 != 0) goto L66
            java.lang.String r2 = r0.d
            boolean r2 = io.appmetrica.analytics.impl.Em.a(r2)
            if (r2 == 0) goto L4a
            java.lang.String r2 = r0.f589a
            boolean r2 = io.appmetrica.analytics.impl.Em.a(r2)
            if (r2 == 0) goto L4a
            java.lang.String r2 = r0.b
            boolean r2 = io.appmetrica.analytics.impl.Em.a(r2)
            if (r2 == 0) goto L4a
            r1 = r3
        L4a:
            r2 = r1 ^ 1
            io.appmetrica.analytics.impl.dn r4 = r8.f940a
            io.appmetrica.analytics.impl.T3 r4 = r4.k
            io.appmetrica.analytics.impl.Dm r5 = r8.d()
            java.util.Map r5 = r5.h
            io.appmetrica.analytics.impl.dn r8 = r8.f940a
            io.appmetrica.analytics.impl.Q3 r8 = r8.j
            r4.getClass()
            boolean r8 = io.appmetrica.analytics.impl.T3.a(r5, r0, r8)
            if (r1 == 0) goto L66
            if (r8 != 0) goto L66
            return r3
        L66:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0176cn.g():boolean");
    }

    public final C0261g5 a() {
        return this.f940a.f;
    }

    public final void b(Hm hm) {
        this.f940a.l.a(hm);
        Gm gm = this.f940a.g;
        gm.b.a(hm.f589a);
        gm.b.b(hm.b);
        bp bpVar = gm.b.f883a;
        bp.a(bpVar.f921a);
        bp.a(bpVar.b);
        gm.f573a.save(hm.c);
        this.f940a.e.a(hm);
    }

    public final boolean a(List<String> list, Map<String, String> map) {
        return !Em.a(e(), list, map, new C0150bn(this));
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.Hm a(io.appmetrica.analytics.impl.Fm r9, io.appmetrica.analytics.impl.Dm r10, long r11) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0176cn.a(io.appmetrica.analytics.impl.Fm, io.appmetrica.analytics.impl.Dm, long):io.appmetrica.analytics.impl.Hm");
    }

    public final void a(Hm hm) {
        ArrayList arrayList;
        C0202dn c0202dn = this.f940a;
        C0304hm c0304hm = c0202dn.d;
        String str = c0202dn.b;
        synchronized (c0304hm.f1029a.b) {
            C0355jm c0355jm = c0304hm.f1029a;
            c0355jm.c = hm;
            Collection collection = (Collection) c0355jm.f1062a.f770a.get(str);
            if (collection == null) {
                arrayList = new ArrayList();
            } else {
                arrayList = new ArrayList(collection);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC0588sm) it.next()).a(hm);
        }
    }

    public final void a(EnumC0407lm enumC0407lm) {
        ArrayList arrayList;
        this.c = null;
        C0202dn c0202dn = this.f940a;
        C0304hm c0304hm = c0202dn.d;
        String str = c0202dn.f.f1000a;
        Hm e = e();
        synchronized (c0304hm.f1029a.b) {
            Collection collection = (Collection) c0304hm.f1029a.f1062a.f770a.get(str);
            if (collection == null) {
                arrayList = new ArrayList();
            } else {
                arrayList = new ArrayList(collection);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC0588sm) it.next()).a(enumC0407lm, e);
        }
    }

    public final void a(Bm bm) {
        this.f940a.l.a(bm);
        Dm d = d();
        if (d.k) {
            List list = d.j;
            if (list != null && !list.isEmpty()) {
                if (Oo.a(list, d.e)) {
                    return;
                }
                Hm e = e();
                Lm lm = e.c;
                Km a2 = lm.a(lm.m);
                String str = e.f589a;
                String str2 = e.b;
                a2.g = list;
                Hm hm = new Hm(str, str2, new Lm(a2));
                b(hm);
                a(hm);
                return;
            }
            List list2 = d.e;
            if (list2 == null || !(!list2.isEmpty())) {
                return;
            }
            Hm e2 = e();
            Lm lm2 = e2.c;
            Km a3 = lm2.a(lm2.m);
            String str3 = e2.f589a;
            String str4 = e2.b;
            a3.g = null;
            Hm hm2 = new Hm(str3, str4, new Lm(a3));
            b(hm2);
            a(hm2);
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(io.appmetrica.analytics.impl.Fm r5, io.appmetrica.analytics.impl.Dm r6, java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r7) {
        /*
            r4 = this;
            boolean r0 = io.appmetrica.analytics.impl.Oo.a(r7)
            r1 = 0
            if (r0 != 0) goto L32
            java.lang.String r0 = "Date"
            java.lang.Object r7 = io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils.getFromMapIgnoreCase(r7, r0)
            java.util.List r7 = (java.util.List) r7
            boolean r0 = io.appmetrica.analytics.impl.Oo.a(r7)
            if (r0 != 0) goto L32
            r0 = 0
            java.lang.Object r7 = r7.get(r0)     // Catch: java.lang.Throwable -> L32
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L32
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> L32
            java.lang.String r2 = "E, d MMM yyyy HH:mm:ss z"
            java.util.Locale r3 = java.util.Locale.US     // Catch: java.lang.Throwable -> L32
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L32
            java.util.Date r7 = r0.parse(r7)     // Catch: java.lang.Throwable -> L32
            long r2 = r7.getTime()     // Catch: java.lang.Throwable -> L32
            java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L32
            goto L33
        L32:
            r7 = r1
        L33:
            if (r7 == 0) goto L3a
            long r2 = r7.longValue()
            goto L3c
        L3a:
            r2 = 0
        L3c:
            java.lang.Long r7 = r5.l
            io.appmetrica.analytics.impl.zk r0 = io.appmetrica.analytics.impl.AbstractC0742yk.f1306a
            r0.a(r2, r7)
            io.appmetrica.analytics.impl.Hm r5 = r4.a(r5, r6, r2)
            r4.c = r1
            r4.b(r5)
            r4.a(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0176cn.a(io.appmetrica.analytics.impl.Fm, io.appmetrica.analytics.impl.Dm, java.util.Map):void");
    }
}
