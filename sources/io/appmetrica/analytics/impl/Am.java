package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.arizonagames.feature.minigames.ashinspection.AshInspectionProtocol;
import com.google.android.gms.common.internal.ImagesContract;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
public final class Am {
    public final C0112ab f471a;
    public final C0550ra b;
    public final C0120aj c;
    public final C0116af d;
    public final C0356jn e;
    public final C0673w3 f;
    public final B2 g;
    public final Jb h;
    public final C0279gn i;
    public final Rd j;
    public final Y9 k;

    public Am() {
        this(new Jb(), new C0112ab(), new C0550ra(), new C0120aj(), new C0116af(), new C0356jn(), new C0673w3(), new B2(), new C0279gn(), new Rd(), new Y9());
    }

    public final void a(Fm fm, Hb hb) {
        String str;
        long j;
        long j2;
        String str2;
        ArrayList a2;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        JSONObject optJSONObject4 = hb.optJSONObject("queries");
        if (optJSONObject4 != null && (optJSONObject2 = optJSONObject4.optJSONObject("list")) != null && (optJSONObject3 = optJSONObject2.optJSONObject("host")) != null) {
            fm.g = optJSONObject3.optString(ImagesContract.URL, null);
        }
        Object jSONObject = new JSONObject();
        try {
            jSONObject = hb.get("distribution_customization");
        } catch (Throwable unused) {
        }
        JSONObject optJSONObject5 = ((JSONObject) jSONObject).optJSONObject("clids");
        if (optJSONObject5 != null) {
            HashMap hashMap = new HashMap();
            Iterator<String> keys = optJSONObject5.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject6 = optJSONObject5.optJSONObject(next);
                if (optJSONObject6 != null && optJSONObject6.has("value")) {
                    hashMap.put(next, optJSONObject6.getString("value"));
                }
            }
            fm.j = AbstractC0305hn.a((Map) hashMap);
        }
        JSONObject optJSONObject7 = hb.optJSONObject("locale");
        String str3 = "";
        if (optJSONObject7 == null || (optJSONObject = optJSONObject7.optJSONObject("country")) == null || !optJSONObject.optBoolean("reliable", false)) {
            str = "";
        } else {
            str = optJSONObject.optString("value", "");
        }
        fm.m = str;
        JSONObject optJSONObject8 = hb.optJSONObject(AshInspectionProtocol.REASON_TIME);
        if (optJSONObject8 != null) {
            try {
                fm.l = Long.valueOf(optJSONObject8.getLong("max_valid_difference_seconds"));
            } catch (Throwable unused2) {
            }
        }
        Xm xm = new Xm();
        JSONObject optJSONObject9 = hb.optJSONObject("stat_sending");
        if (optJSONObject9 != null) {
            xm.f850a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(optJSONObject9, "disabled_reporting_interval_seconds", xm.f850a);
        }
        this.e.getClass();
        fm.p = new C0330in(xm.f850a);
        this.b.getClass();
        Tm tm = new Tm();
        try {
            Object jSONObject2 = new JSONObject();
            try {
                jSONObject2 = hb.get("features");
            } catch (Throwable unused3) {
            }
            JSONObject optJSONObject10 = ((JSONObject) jSONObject2).optJSONObject("list");
            if (optJSONObject10 != null) {
                A4 a4 = new A4();
                a4.f457a = C0550ra.a(optJSONObject10, "permissions_collecting", tm.f788a);
                a4.b = C0550ra.a(optJSONObject10, "features_collecting", tm.b);
                a4.c = C0550ra.a(optJSONObject10, "google_aid", tm.c);
                a4.d = C0550ra.a(optJSONObject10, "sim_info", tm.d);
                a4.e = C0550ra.a(optJSONObject10, "huawei_oaid", tm.e);
                a4.f = optJSONObject10.has("ssl_pinning") ? Boolean.valueOf(optJSONObject10.getJSONObject("ssl_pinning").getBoolean("enabled")) : null;
                fm.b = new C4(a4);
            }
        } catch (Throwable unused4) {
        }
        this.f471a.getClass();
        try {
            Object jSONObject3 = new JSONObject();
            try {
                jSONObject3 = hb.get("query_hosts");
            } catch (Throwable unused5) {
            }
            JSONObject optJSONObject11 = ((JSONObject) jSONObject3).optJSONObject("list");
            if (optJSONObject11 != null) {
                try {
                    str2 = optJSONObject11.getJSONObject("get_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused6) {
                    str2 = "";
                }
                if (!TextUtils.isEmpty(str2)) {
                    fm.d = str2;
                }
                ArrayList a3 = C0112ab.a(optJSONObject11, "report");
                if (!Oo.a((Collection) a3)) {
                    fm.e = a3;
                }
                try {
                    str3 = optJSONObject11.getJSONObject("report_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused7) {
                }
                if (!TextUtils.isEmpty(str3)) {
                    fm.f = str3;
                }
                ArrayList a5 = C0112ab.a(optJSONObject11, "startup");
                if (!Oo.a((Collection) a5)) {
                    fm.c = a5;
                }
                ArrayList a6 = C0112ab.a(optJSONObject11, "diagnostic");
                if (!Oo.a((Collection) a6)) {
                    fm.n = a6;
                }
                HashMap hashMap2 = new HashMap();
                Iterator<String> keys2 = optJSONObject11.keys();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    if (!C0112ab.f891a.contains(next2) && (a2 = C0112ab.a(optJSONObject11, next2)) != null) {
                        hashMap2.put(next2, a2);
                    }
                }
                fm.o = hashMap2;
            }
        } catch (Throwable unused8) {
        }
        this.c.getClass();
        Ym ym = new Ym();
        JSONObject optJSONObject12 = hb.optJSONObject("retry_policy");
        int i = ym.w;
        int i2 = ym.x;
        if (optJSONObject12 != null) {
            i = optJSONObject12.optInt("max_interval_seconds", i);
            i2 = optJSONObject12.optInt("exponential_multiplier", ym.x);
        }
        fm.q = new RetryPolicyConfig(i, i2);
        this.d.getClass();
        if (fm.b.f494a) {
            JSONObject optJSONObject13 = hb.optJSONObject("permissions_collecting");
            Vm vm = new Vm();
            if (optJSONObject13 != null) {
                j = optJSONObject13.optLong("check_interval_seconds", vm.f820a);
                j2 = optJSONObject13.optLong("force_send_interval_seconds", vm.b);
            } else {
                j = vm.f820a;
                j2 = vm.b;
            }
            fm.k = new Ye(j, j2);
        }
        C0673w3 c0673w3 = this.f;
        c0673w3.getClass();
        Qm qm = new Qm();
        JSONObject optJSONObject14 = hb.optJSONObject("cache_control");
        if (optJSONObject14 != null) {
            qm.f744a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(optJSONObject14, "last_known_location_ttl", qm.f744a);
        }
        c0673w3.f1264a.getClass();
        fm.r = new C0595t3(qm.f744a);
        this.g.getClass();
        B2.a(fm, hb);
        C0279gn c0279gn = this.i;
        c0279gn.getClass();
        JSONObject optJSONObject15 = hb.optJSONObject("startup_update");
        Wm wm = new Wm();
        Integer a7 = Ib.a(optJSONObject15, "interval_seconds", null);
        if (a7 != null) {
            wm.f838a = a7.intValue();
        }
        c0279gn.f1009a.getClass();
        fm.t = new C0227en(wm.f838a);
        Map<String, C0735yd> b = this.j.f752a.b();
        Qd qd = new Qd(hb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C0735yd> entry : b.entrySet()) {
            Object invoke = qd.invoke(entry);
            if (invoke != null) {
                linkedHashMap.put(entry.getKey(), invoke);
            }
        }
        fm.u = linkedHashMap;
        X9 x9 = this.k.f862a;
        Sm sm = new Sm();
        JSONObject optJSONObject16 = hb.optJSONObject("external_attribution");
        if (optJSONObject16 != null) {
            sm.f774a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(optJSONObject16, "collecting_interval_seconds", sm.f774a);
        }
        x9.getClass();
        fm.v = new W9(sm.f774a);
    }

    public Am(Jb jb, C0112ab c0112ab, C0550ra c0550ra, C0120aj c0120aj, C0116af c0116af, C0356jn c0356jn, C0673w3 c0673w3, B2 b2, C0279gn c0279gn, Rd rd, Y9 y9) {
        this.f471a = c0112ab;
        this.b = c0550ra;
        this.c = c0120aj;
        this.d = c0116af;
        this.e = c0356jn;
        this.f = c0673w3;
        this.g = b2;
        this.h = jb;
        this.i = c0279gn;
        this.j = rd;
        this.k = y9;
    }
}
