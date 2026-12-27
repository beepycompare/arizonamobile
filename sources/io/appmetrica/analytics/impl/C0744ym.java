package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
public final class C0744ym {
    public final HashSet f1305a;
    public final HashMap b;
    public final C0666vm c;
    public List d;
    public HashMap e;
    public long f;
    public boolean g;
    public long h;
    public final C0659vf i;
    public final Q j;
    public final T3 k;
    public final P6 l;
    public final C0473oa m;
    public final C0447na n;
    public final So o;

    public C0744ym(Context context, C0659vf c0659vf) {
        this(c0659vf, new Q(), new T3(), C0570s4.l().a(context), new P6(), new C0473oa(), new C0447na(), new So());
    }

    public final synchronized boolean a(List list) {
        boolean z;
        boolean z2;
        boolean a2 = a(CollectionsKt.intersect(list, Em.f536a));
        Iterator it = list.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            if (this.f1305a.contains((String) it.next())) {
                z2 = true;
                break;
            }
        }
        boolean z3 = Em.b.currentTimeSeconds() > this.h;
        if (a2 && !z2 && !z3) {
            if (!this.g) {
                z = false;
            }
        }
        return z;
    }

    public final void b(IdentifiersResult identifiersResult) {
        if (a(identifiersResult)) {
            return;
        }
        this.b.put("appmetrica_clids", identifiersResult);
    }

    public final void c() {
        C0525qa c0525qa;
        C0659vf d = this.i.i((IdentifiersResult) this.b.get(StartupParamsCallback.APPMETRICA_UUID)).e((IdentifiersResult) this.b.get(StartupParamsCallback.APPMETRICA_DEVICE_ID)).d((IdentifiersResult) this.b.get(StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH)).a((IdentifiersResult) this.b.get("appmetrica_get_ad_url")).b((IdentifiersResult) this.b.get("appmetrica_report_ad_url")).e(this.f).h((IdentifiersResult) this.b.get("appmetrica_clids")).j(AbstractC0305hn.a((Map) this.e)).f((IdentifiersResult) this.b.get("appmetrica_google_adv_id")).g((IdentifiersResult) this.b.get("appmetrica_huawei_oaid")).j((IdentifiersResult) this.b.get("appmetrica_yandex_adv_id")).b(this.g).c(this.l.d).d(this.h);
        C0473oa c0473oa = this.m;
        synchronized (c0473oa) {
            c0525qa = c0473oa.b;
        }
        d.a(c0525qa);
    }

    public final synchronized boolean b() {
        return a(Arrays.asList("appmetrica_clids", StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH, StartupParamsCallback.APPMETRICA_DEVICE_ID, "appmetrica_get_ad_url", "appmetrica_report_ad_url", StartupParamsCallback.APPMETRICA_UUID));
    }

    public C0744ym(C0659vf c0659vf, Q q, T3 t3, Vd vd, P6 p6, C0473oa c0473oa, C0447na c0447na, So so) {
        HashSet hashSet = new HashSet();
        this.f1305a = hashSet;
        this.b = new HashMap();
        this.c = new C0666vm();
        hashSet.add("appmetrica_google_adv_id");
        hashSet.add("appmetrica_huawei_oaid");
        hashSet.add("appmetrica_yandex_adv_id");
        this.i = c0659vf;
        this.j = q;
        this.k = t3;
        this.l = p6;
        this.m = c0473oa;
        this.n = c0447na;
        this.o = so;
        a(vd.a(), c0659vf.q());
        a(StartupParamsCallback.APPMETRICA_DEVICE_ID, c0659vf.j());
        a(StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH, c0659vf.i());
        a("appmetrica_get_ad_url", c0659vf.d());
        a("appmetrica_report_ad_url", c0659vf.e());
        b(c0659vf.o());
        a("appmetrica_google_adv_id", c0659vf.l());
        a("appmetrica_huawei_oaid", c0659vf.m());
        a("appmetrica_yandex_adv_id", c0659vf.r());
        p6.a(c0659vf.h());
        c0473oa.a(c0659vf.k());
        this.d = c0659vf.g();
        String i = c0659vf.i((String) null);
        this.e = i != null ? AbstractC0305hn.a(i) : null;
        this.g = c0659vf.a(true);
        this.f = c0659vf.b(0L);
        this.h = c0659vf.n();
        c();
    }

    public final boolean a() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.b.get("appmetrica_clids");
        if (!a(identifiersResult) && identifiersResult.id.isEmpty()) {
            return Oo.a((Map) this.e);
        }
        return true;
    }

    public final void a(IdentifiersResult identifiersResult, IdentifiersResult identifiersResult2) {
        if (identifiersResult != null) {
            So so = this.o;
            String str = identifiersResult.id;
            so.getClass();
            if (So.a(str)) {
                this.b.put(StartupParamsCallback.APPMETRICA_UUID, identifiersResult);
            }
        }
        String str2 = identifiersResult == null ? null : identifiersResult.id;
        String str3 = identifiersResult2.id;
        if (str2 == null || !(str3 == null || str2.equals(str3))) {
            Oj.f710a.reportError((str2 == null ? "null_uuid" : "wrong_uuid").concat("_on_client"), "The only true uuid: " + str2 + "; backup uuid: " + str3);
        }
    }

    public static boolean a(IdentifiersResult identifiersResult) {
        return identifiersResult == null || identifiersResult.id == null;
    }

    public final void a(String str, IdentifiersResult identifiersResult) {
        if (identifiersResult == null || StringUtils.isNullOrEmpty(identifiersResult.id)) {
            return;
        }
        this.b.put(str, identifiersResult);
    }

    public final synchronized boolean a(Collection collection) {
        Boolean bool;
        String str;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            IdentifiersResult identifiersResult = (IdentifiersResult) this.b.get(str2);
            if (identifiersResult == null) {
                identifiersResult = (IdentifiersResult) this.l.c.get(str2);
            }
            if (identifiersResult == null) {
                C0525qa c0525qa = this.m.b;
                if (!Intrinsics.areEqual(str2, "appmetrica_lib_ssl_enabled") || (bool = c0525qa.f1167a) == null) {
                    identifiersResult = null;
                } else {
                    boolean booleanValue = bool.booleanValue();
                    IdentifierStatus identifierStatus = c0525qa.b;
                    String str3 = c0525qa.c;
                    if (booleanValue) {
                        str = "true";
                    } else if (!booleanValue) {
                        str = "false";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    identifiersResult = new IdentifiersResult(str, identifierStatus, str3);
                }
            }
            if ("appmetrica_clids".equals(str2)) {
                if (this.g || a(identifiersResult) || (identifiersResult.id.isEmpty() && !Oo.a((Map) this.e))) {
                    return false;
                }
            } else if ("appmetrica_lib_ssl_enabled".equals(str2)) {
                if (identifiersResult == null) {
                    return false;
                }
            } else if (identifiersResult == null || StringUtils.isNullOrEmpty(identifiersResult.id)) {
                return false;
            }
        }
        return true;
    }
}
