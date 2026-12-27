package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
public final class C0537qm implements InterfaceC0562rm {
    public static final Map k = Collections.unmodifiableMap(new C0459nm());
    public final Qi b;
    public final C0744ym c;
    public final Handler d;
    public PublicLogger e;
    public HashMap i;
    public final List f1177a = Arrays.asList(StartupParamsCallback.APPMETRICA_UUID, StartupParamsCallback.APPMETRICA_DEVICE_ID, StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH, "appmetrica_get_ad_url", "appmetrica_report_ad_url", "appmetrica_clids");
    public final Object g = new Object();
    public final WeakHashMap h = new WeakHashMap();
    public boolean j = false;
    public final C0485om f = new C0485om(this);

    public C0537qm(Qi qi, C0744ym c0744ym, Handler handler) {
        this.b = qi;
        this.c = c0744ym;
        this.d = handler;
    }

    public final void a(StartupParamsCallback startupParamsCallback, List<String> list, Map<String, String> map) {
        synchronized (this.g) {
            C0744ym c0744ym = this.c;
            c0744ym.getClass();
            if (!Oo.a((Map) map) && !Oo.a(map, c0744ym.e)) {
                c0744ym.e = new HashMap(map);
                c0744ym.g = true;
                c0744ym.c();
            }
            a(startupParamsCallback, list);
            if (this.c.a((List) list)) {
                a(list, new C0511pm(this, startupParamsCallback), map, true);
            } else {
                a(new Bundle(), startupParamsCallback);
            }
        }
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0537qm.b(android.os.Bundle):void");
    }

    public final S6 c() {
        return this.f;
    }

    public final String d() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.c.b.get(StartupParamsCallback.APPMETRICA_DEVICE_ID);
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.id;
    }

    public final C0576sa e() {
        C0525qa c0525qa;
        C0744ym c0744ym = this.c;
        C0447na c0447na = c0744ym.n;
        C0473oa c0473oa = c0744ym.m;
        synchronized (c0473oa) {
            c0525qa = c0473oa.b;
        }
        c0447na.getClass();
        Boolean bool = c0525qa.f1170a;
        return new C0576sa();
    }

    public final long f() {
        return this.c.f;
    }

    public final String g() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.c.b.get(StartupParamsCallback.APPMETRICA_UUID);
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.id;
    }

    public final void h() {
        WeakHashMap weakHashMap = new WeakHashMap();
        for (Map.Entry entry : this.h.entrySet()) {
            List list = (List) entry.getValue();
            if (this.c.a((Collection) list)) {
                weakHashMap.put((StartupParamsCallback) entry.getKey(), list);
            }
        }
        for (Map.Entry entry2 : weakHashMap.entrySet()) {
            StartupParamsCallback startupParamsCallback = (StartupParamsCallback) entry2.getKey();
            if (startupParamsCallback != null) {
                a(new Bundle(), startupParamsCallback);
            }
        }
        weakHashMap.clear();
    }

    public final void i() {
        synchronized (this.g) {
            if (!this.j || this.c.b()) {
                this.j = true;
                a(this.f1177a, this.f, this.i, false);
            }
        }
    }

    public final void a(Bundle bundle) {
        b(bundle, null);
    }

    public final void a(PublicLogger publicLogger) {
        this.e = publicLogger;
    }

    public final void a(List list, S6 s6, Map map, boolean z) {
        T6 t6 = new T6(this.d, s6);
        Qi qi = this.b;
        qi.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.impl.IdentifiersData", new C0681wb(t6, list, map, z));
        Db db = Db.EVENT_TYPE_UNDEFINED;
        PublicLogger anonymousInstance = PublicLogger.getAnonymousInstance();
        Set set = Q9.f735a;
        C0183d4 c0183d4 = new C0183d4("", "", 1536, 0, anonymousInstance);
        c0183d4.m = bundle;
        V4 v4 = qi.f741a;
        qi.a(Qi.a(c0183d4, v4), v4, 1, (Map) null);
    }

    public final void a(Map<String, String> map) {
        if (Oo.a((Map) map)) {
            return;
        }
        synchronized (this.g) {
            HashMap b = AbstractC0305hn.b(map);
            this.i = b;
            this.b.a(b);
            C0744ym c0744ym = this.c;
            c0744ym.getClass();
            if (!Oo.a((Map) b) && !Oo.a(b, c0744ym.e)) {
                c0744ym.e = new HashMap(b);
                c0744ym.g = true;
                c0744ym.c();
            }
        }
    }

    public final void b(Bundle bundle, StartupParamsCallback startupParamsCallback) {
        synchronized (this.g) {
            b(bundle);
            h();
            if (startupParamsCallback != null) {
                a(bundle, startupParamsCallback);
            }
        }
    }

    public final void a(String str) {
        synchronized (this.g) {
            this.b.a(str);
        }
    }

    public final void b(List<String> list) {
        synchronized (this.g) {
            List list2 = this.c.d;
            if (Oo.a((Collection) list)) {
                if (!Oo.a((Collection) list2)) {
                    C0744ym c0744ym = this.c;
                    c0744ym.d = null;
                    c0744ym.i.a((List<String>) null);
                    this.b.a((List) null);
                }
            } else if (!Oo.a(list, list2)) {
                C0744ym c0744ym2 = this.c;
                c0744ym2.d = list;
                c0744ym2.i.a(list);
                this.b.a(list);
            } else {
                this.b.a(list2);
            }
        }
    }

    public final void a(Bundle bundle, StartupParamsCallback startupParamsCallback) {
        EnumC0407lm enumC0407lm;
        if (this.h.containsKey(startupParamsCallback)) {
            List list = (List) this.h.get(startupParamsCallback);
            if (this.c.a((Collection) list)) {
                startupParamsCallback.onReceive(a(list));
            } else {
                StartupParamsCallback.Reason reason = null;
                if (bundle.containsKey("startup_error_key_code")) {
                    int i = bundle.getInt("startup_error_key_code");
                    enumC0407lm = EnumC0407lm.UNKNOWN;
                    if (i == 1) {
                        enumC0407lm = EnumC0407lm.NETWORK;
                    } else if (i == 2) {
                        enumC0407lm = EnumC0407lm.PARSE;
                    }
                } else {
                    enumC0407lm = null;
                }
                if (enumC0407lm == null) {
                    if (!this.c.a()) {
                        PublicLogger publicLogger = this.e;
                        if (publicLogger != null) {
                            publicLogger.warning("Clids error. Passed clids: %s, and clids from server are empty.", this.i);
                        }
                        reason = new StartupParamsCallback.Reason("INCONSISTENT_CLIDS");
                    } else {
                        enumC0407lm = EnumC0407lm.UNKNOWN;
                    }
                }
                if (reason == null) {
                    reason = (StartupParamsCallback.Reason) CollectionUtils.getOrDefault(k, enumC0407lm, StartupParamsCallback.Reason.UNKNOWN);
                }
                startupParamsCallback.onRequestError(reason, a(list));
            }
            this.h.remove(startupParamsCallback);
            if (this.h.isEmpty()) {
                C0540r0 c0540r0 = this.b.d;
                synchronized (c0540r0.f) {
                    c0540r0.c = false;
                    c0540r0.c();
                }
            }
        }
    }

    public final void b(String str) {
        synchronized (this.g) {
            this.b.b(str);
        }
    }

    public final Map<String, String> b() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.c.b.get("appmetrica_clids");
        String str = identifiersResult == null ? null : identifiersResult.id;
        if (!TextUtils.isEmpty(str)) {
            return Ib.a(str);
        }
        return this.i;
    }

    public final StartupParamsCallback.Result a(List list) {
        HashMap hashMap = new HashMap();
        C0744ym c0744ym = this.c;
        synchronized (c0744ym) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                IdentifiersResult identifiersResult = (IdentifiersResult) c0744ym.b.get(str);
                if (identifiersResult != null) {
                    hashMap.put(str, c0744ym.c.a(identifiersResult));
                }
            }
            c0744ym.l.a(list, hashMap);
            c0744ym.m.a(list, hashMap);
        }
        return new StartupParamsCallback.Result(hashMap);
    }

    public final void a(StartupParamsCallback startupParamsCallback, List list) {
        if (this.h.isEmpty()) {
            C0540r0 c0540r0 = this.b.d;
            synchronized (c0540r0.f) {
                c0540r0.c = true;
                c0540r0.b();
            }
        }
        this.h.put(startupParamsCallback, list);
    }

    public final AdvIdentifiersResult a() {
        C0744ym c0744ym = this.c;
        c0744ym.j.getClass();
        return new AdvIdentifiersResult(Q.a((IdentifiersResult) c0744ym.b.get("appmetrica_google_adv_id")), Q.a((IdentifiersResult) c0744ym.b.get("appmetrica_huawei_oaid")), Q.a((IdentifiersResult) c0744ym.b.get("appmetrica_yandex_adv_id")));
    }
}
