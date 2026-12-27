package io.appmetrica.analytics.impl;

import kotlin.text.StringsKt;
import org.json.JSONObject;
public final class BinderC0404lj extends Ka {
    public final C0456nj f1090a;
    public final ServiceConnectionC0430mj b;

    public BinderC0404lj(C0456nj c0456nj, ServiceConnectionC0430mj serviceConnectionC0430mj) {
        this.f1090a = c0456nj;
        this.b = serviceConnectionC0430mj;
    }

    @Override
    public final void a(String str) {
        Lg jg;
        C0456nj.a(this.f1090a, this.b);
        Dg dg = this.b.f1106a;
        this.f1090a.getClass();
        if (str != null && !StringsKt.isBlank(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("REFERRER_ID_KEY");
                if (StringsKt.isBlank(string)) {
                    jg = new Jg("RuStore referrer id is empty", null, 2, null);
                } else {
                    jg = new Kg(new Bg(string, jSONObject.optLong("RECEIVED_TIMESTAMP_KEY") / 1000, jSONObject.optLong("INSTALL_APP_TIMESTAMP_KEY") / 1000, 4));
                }
            } catch (Throwable th) {
                jg = new Jg("Failed to parse RuStore referrer payload", th);
            }
        } else {
            jg = new Jg("RuStore referrer payload is empty", null, 2, null);
        }
        dg.a(jg);
    }

    @Override
    public final void a(int i, String str) {
        C0456nj.a(this.f1090a, this.b);
        this.b.f1106a.a(new Jg("RuStore referrer error " + i + ": " + str, null, 2, null));
    }
}
