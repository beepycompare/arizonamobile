package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
public final class C0659vf extends Yd {
    public static final C0737yf d = new C0737yf("UUID_RESULT", null);
    public static final C0737yf e = new C0737yf("DEVICE_ID_RESULT", null);
    public static final C0737yf f = new C0737yf("DEVICE_ID_HASH_RESULT", null);
    public static final C0737yf g = new C0737yf("AD_URL_GET_RESULT", null);
    public static final C0737yf h = new C0737yf("AD_URL_REPORT_RESULT", null);
    public static final C0737yf i = new C0737yf("CUSTOM_HOSTS", null);
    public static final C0737yf j = new C0737yf("SERVER_TIME_OFFSET", null);
    public static final C0737yf k = new C0737yf("RESPONSE_CLIDS_RESULT", null);
    public static final C0737yf l = new C0737yf("CUSTOM_SDK_HOSTS", null);
    public static final C0737yf m = new C0737yf("CLIENT_CLIDS", null);
    public static final C0737yf n = new C0737yf("DEFERRED_DEEP_LINK_WAS_CHECKED", null);
    public static final C0737yf o = new C0737yf("API_LEVEL", null);
    public static final C0737yf p = new C0737yf("NEXT_STARTUP_TIME", null);
    public static final C0737yf q = new C0737yf("GAID", null);
    public static final C0737yf r = new C0737yf("HOAID", null);
    public static final C0737yf s = new C0737yf("YANDEX_ADV_ID", null);
    public static final C0737yf t = new C0737yf("CLIENT_CLIDS_CHANGED_AFTER_LAST_IDENTIFIERS_UPDATE", null);
    public static final C0737yf u = new C0737yf("SCREEN_INFO", null);
    public static final C0737yf v = new C0737yf("SCREEN_SIZE_CHECKED_BY_DEPRECATED", null);
    public static final C0737yf w = new C0737yf("FEATURES", null);
    public static final C0737yf x = new C0737yf("APPMETRICA_CLIENT_CONFIG", null);

    public C0659vf(InterfaceC0344jb interfaceC0344jb) {
        super(interfaceC0344jb);
    }

    public final boolean a(boolean z) {
        return this.f1283a.getBoolean(t.b, z);
    }

    public final long b(long j2) {
        return this.f1283a.getLong(j.f1300a, j2);
    }

    public final C0659vf c(IdentifiersResult identifiersResult) {
        return a(l.b, identifiersResult);
    }

    public final IdentifiersResult d() {
        return h(g.b);
    }

    public final C0659vf f(IdentifiersResult identifiersResult) {
        return a(q.b, identifiersResult);
    }

    public final List<String> g() {
        String string = this.f1283a.getString(i.b, null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return Ib.b(string);
    }

    public final IdentifiersResult h() {
        return h(l.b);
    }

    public final IdentifiersResult i() {
        return h(f.b);
    }

    public final IdentifiersResult j() {
        return h(e.b);
    }

    public final C0525qa k() {
        String string = this.f1283a.getString(w.b, null);
        try {
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                return new C0525qa(JsonUtils.optBooleanOrNull(jSONObject, "libSslEnabled"), IdentifierStatus.from(JsonUtils.optStringOrNull(jSONObject, "STATUS")), JsonUtils.optStringOrNull(jSONObject, "ERROR_EXPLANATION"));
            }
        } catch (Throwable unused) {
        }
        return new C0525qa(null, IdentifierStatus.UNKNOWN, null);
    }

    public final IdentifiersResult l() {
        return h(q.b);
    }

    public final IdentifiersResult m() {
        return h(r.b);
    }

    public final long n() {
        return this.f1283a.getLong(p.b, 0L);
    }

    public final IdentifiersResult o() {
        return h(k.b);
    }

    public final ScreenInfo p() {
        return Ib.e(this.f1283a.getString(u.b, null));
    }

    public final IdentifiersResult q() {
        return h(d.b);
    }

    public final IdentifiersResult r() {
        return h(s.b);
    }

    public final boolean s() {
        return this.f1283a.getBoolean(n.b, false);
    }

    public final boolean t() {
        return this.f1283a.getBoolean(v.b, false);
    }

    public final C0659vf u() {
        return (C0659vf) d(n.b, true);
    }

    public final void v() {
        d(v.b, true);
    }

    public final IdentifiersResult e() {
        return h(h.b);
    }

    public final long a(long j2) {
        return this.f1283a.getLong(o.b, j2);
    }

    public final C0659vf b(IdentifiersResult identifiersResult) {
        return a(h.b, identifiersResult);
    }

    public final C0659vf c(long j2) {
        return (C0659vf) d(o.b, j2);
    }

    public final C0659vf d(IdentifiersResult identifiersResult) {
        return a(f.b, identifiersResult);
    }

    public final AppMetricaConfig.Builder f() {
        String string = this.f1283a.getString(x.b, null);
        if (string == null) {
            return null;
        }
        return new X3().a(string);
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.internal.IdentifiersResult h(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            io.appmetrica.analytics.impl.jb r4 = r4.f1283a     // Catch: java.lang.Throwable -> L2a
            java.lang.String r4 = r4.getString(r5, r0)     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L2a
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2a
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L2a
            io.appmetrica.analytics.internal.IdentifiersResult r4 = new io.appmetrica.analytics.internal.IdentifiersResult     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = "ID"
            java.lang.String r1 = io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils.optStringOrNull(r5, r1)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = "STATUS"
            java.lang.String r2 = io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils.optStringOrNull(r5, r2)     // Catch: java.lang.Throwable -> L2a
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r2 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.from(r2)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "ERROR_EXPLANATION"
            java.lang.String r5 = io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils.optStringOrNull(r5, r3)     // Catch: java.lang.Throwable -> L2a
            r4.<init>(r1, r2, r5)     // Catch: java.lang.Throwable -> L2a
            goto L2b
        L2a:
            r4 = r0
        L2b:
            if (r4 != 0) goto L36
            io.appmetrica.analytics.internal.IdentifiersResult r4 = new io.appmetrica.analytics.internal.IdentifiersResult
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r5 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.UNKNOWN
            java.lang.String r1 = "no identifier in preferences"
            r4.<init>(r0, r5, r1)
        L36:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0659vf.h(java.lang.String):io.appmetrica.analytics.internal.IdentifiersResult");
    }

    public final C0659vf i(IdentifiersResult identifiersResult) {
        return a(d.b, identifiersResult);
    }

    public final C0659vf j(IdentifiersResult identifiersResult) {
        return a(s.b, identifiersResult);
    }

    public final C0659vf e(IdentifiersResult identifiersResult) {
        return a(e.b, identifiersResult);
    }

    public final C0659vf g(IdentifiersResult identifiersResult) {
        return a(r.b, identifiersResult);
    }

    public final C0659vf a(IdentifiersResult identifiersResult) {
        return a(g.b, identifiersResult);
    }

    public final C0659vf b(boolean z) {
        return (C0659vf) d(t.b, z);
    }

    public final C0659vf d(long j2) {
        return (C0659vf) d(p.b, j2);
    }

    public final String i(String str) {
        return this.f1283a.getString(m.b, str);
    }

    public final C0659vf j(String str) {
        return (C0659vf) d(m.b, str);
    }

    public final C0659vf e(long j2) {
        return (C0659vf) d(j.b, j2);
    }

    @Override
    public final String g(String str) {
        return new C0737yf(str, null).b;
    }

    public final C0659vf a(List<String> list) {
        return (C0659vf) d(i.b, Oo.a((Collection) list) ? null : new JSONArray((Collection) list).toString());
    }

    public final C0659vf h(IdentifiersResult identifiersResult) {
        return a(k.b, identifiersResult);
    }

    public final C0659vf a(C0525qa c0525qa) {
        String str = w.b;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("libSslEnabled", c0525qa.f1167a).put("STATUS", c0525qa.b.getValue()).putOpt("ERROR_EXPLANATION", c0525qa.c);
        } catch (Throwable unused) {
        }
        return (C0659vf) d(str, jSONObject.toString());
    }

    @Override
    public final C0659vf e(String str) {
        return (C0659vf) f(new C0737yf(str, null).b);
    }

    public final void a(ScreenInfo screenInfo) {
        d(u.b, Ib.a(screenInfo));
    }

    public final void a(AppMetricaConfig appMetricaConfig) {
        d(x.b, appMetricaConfig.toJson());
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.C0659vf a(java.lang.String r5, io.appmetrica.analytics.internal.IdentifiersResult r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L27
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L27
            r0.<init>()     // Catch: java.lang.Throwable -> L27
            java.lang.String r1 = "ID"
            java.lang.String r2 = r6.id     // Catch: java.lang.Throwable -> L22
            org.json.JSONObject r1 = r0.put(r1, r2)     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = "STATUS"
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r3 = r6.status     // Catch: java.lang.Throwable -> L22
            java.lang.String r3 = r3.getValue()     // Catch: java.lang.Throwable -> L22
            org.json.JSONObject r1 = r1.put(r2, r3)     // Catch: java.lang.Throwable -> L22
            java.lang.String r2 = "ERROR_EXPLANATION"
            java.lang.String r6 = r6.errorExplanation     // Catch: java.lang.Throwable -> L22
            r1.put(r2, r6)     // Catch: java.lang.Throwable -> L22
        L22:
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L27
            goto L28
        L27:
            r6 = 0
        L28:
            if (r6 == 0) goto L2d
            r4.d(r5, r6)
        L2d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0659vf.a(java.lang.String, io.appmetrica.analytics.internal.IdentifiersResult):io.appmetrica.analytics.impl.vf");
    }
}
