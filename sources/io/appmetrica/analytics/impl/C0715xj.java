package io.appmetrica.analytics.impl;

import org.json.JSONObject;
public final class C0715xj extends AbstractC0299hh {
    public final Tf b;

    public C0715xj(C0442n5 c0442n5) {
        this(c0442n5, Na.k().t());
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(c0236f6.getValue()).optJSONObject("preloadInfo");
        } catch (Throwable unused) {
            jSONObject = null;
        }
        this.b.b(Qf.a(jSONObject));
        return false;
    }

    public C0715xj(C0442n5 c0442n5, Tf tf) {
        super(c0442n5);
        this.b = tf;
    }
}
