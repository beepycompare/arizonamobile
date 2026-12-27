package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
public final class C0685wf extends Yd implements ep {
    public static final long d = 0;
    public static final int e = -1;
    public static final String f = "";
    public static final String g = "";
    public static final String r = "SESSION_";
    public static final C0737yf h = new C0737yf("PERMISSIONS_CHECK_TIME", null);
    public static final C0737yf i = new C0737yf("PROFILE_ID", null);
    public static final C0737yf j = new C0737yf("APP_ENVIRONMENT", null);
    public static final C0737yf k = new C0737yf("APP_ENVIRONMENT_REVISION", null);
    public static final C0737yf l = new C0737yf("LAST_APP_VERSION_WITH_FEATURES", null);
    public static final C0737yf m = new C0737yf("APPLICATION_FEATURES", null);
    public static final C0737yf n = new C0737yf("CERTIFICATES_SHA1_FINGERPRINTS", null);
    public static final C0737yf o = new C0737yf("VITAL_DATA", null);
    public static final C0737yf p = new C0737yf("SENT_EXTERNAL_ATTRIBUTIONS", null);
    public static final C0737yf q = new C0737yf("AUTO_COLLECTED_DATA_SUBSCRIBERS", null);
    public static final C0737yf s = new C0737yf("MAIN_REPORTER_EVENTS_TRIGGER_CONDITION_MET", null);

    public C0685wf(InterfaceC0344jb interfaceC0344jb) {
        super(interfaceC0344jb);
    }

    public final C0685wf a(C0359k0 c0359k0) {
        synchronized (this) {
            d(j.b, c0359k0.f1063a);
            d(k.b, c0359k0.b);
        }
        return this;
    }

    public final void b(boolean z) {
        d(s.b, z);
    }

    @Override
    public final Set<String> c() {
        return this.f1283a.b();
    }

    public final C0359k0 d() {
        C0359k0 c0359k0;
        synchronized (this) {
            c0359k0 = new C0359k0(this.f1283a.getString(j.b, "{}"), this.f1283a.getLong(k.b, 0L));
        }
        return c0359k0;
    }

    public final String e() {
        return this.f1283a.getString(m.b, "");
    }

    public final Map<String, Long> f() {
        HashMap hashMap = new HashMap();
        try {
            String string = this.f1283a.getString(q.b, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, Long.valueOf(jSONObject.getLong(next)));
                }
            }
        } catch (Throwable unused) {
        }
        return hashMap;
    }

    @Override
    public final void flushAsync() {
        this.f1283a.flushAsync();
    }

    public final List<String> g() {
        String str = n.b;
        List emptyList = Collections.emptyList();
        String[] strArr = emptyList == null ? null : (String[]) emptyList.toArray(new String[emptyList.size()]);
        String string = this.f1283a.getString(str, null);
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                strArr = new String[jSONArray.length()];
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    strArr[i2] = jSONArray.optString(i2);
                }
            } catch (Throwable unused) {
            }
        }
        if (strArr == null) {
            return null;
        }
        return Arrays.asList(strArr);
    }

    public final int h() {
        return this.f1283a.getInt(l.b, -1);
    }

    public final long i() {
        return this.f1283a.getLong(h.b, 0L);
    }

    public final String j() {
        return this.f1283a.getString(i.b, null);
    }

    public final Map<Integer, String> k() {
        HashMap hashMap = new HashMap();
        try {
            String string = this.f1283a.getString(p.b, null);
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(Integer.valueOf(Integer.parseInt(next)), jSONObject.getString(next));
                }
            }
        } catch (Throwable unused) {
        }
        return hashMap;
    }

    @Override
    public final String b() {
        return this.f1283a.getString(o.b, null);
    }

    public final String h(String str) {
        return this.f1283a.getString(new C0737yf(r, str).b, "");
    }

    public final C0685wf i(String str) {
        return (C0685wf) d(m.b, str);
    }

    public final C0685wf j(String str) {
        return (C0685wf) d(i.b, str);
    }

    public final C0685wf e(String str, String str2) {
        return (C0685wf) d(new C0737yf(r, str).b, str2);
    }

    public final void b(Map<Integer, String> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey().toString(), entry.getValue());
            } catch (Throwable unused) {
            }
        }
        d(p.b, jSONObject.toString());
    }

    public final C0685wf a(long j2) {
        return (C0685wf) d(h.b, j2);
    }

    public final C0685wf a(int i2) {
        return (C0685wf) d(l.b, i2);
    }

    @Override
    public final String g(String str) {
        return new C0737yf(str, null).b;
    }

    public final C0685wf a(List<String> list) {
        return (C0685wf) a(n.b, list);
    }

    public final boolean a(boolean z) {
        return this.f1283a.getBoolean(s.b, z);
    }

    @Override
    public final void a(String str) {
        d(o.b, str);
    }

    @Override
    public final void a() {
        super.a();
    }

    public final void a(Map<String, Long> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (Throwable unused) {
            }
        }
        d(q.b, jSONObject.toString());
    }
}
