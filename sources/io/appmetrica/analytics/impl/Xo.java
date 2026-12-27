package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import org.json.JSONObject;
public final class Xo implements Wo {
    public final V8 f849a;

    public Xo() {
        this(new V8());
    }

    @Override
    public final byte[] a(C0291h9 c0291h9, Eh eh) {
        if (!((C0442n5) eh.l).B() && !TextUtils.isEmpty(c0291h9.b)) {
            try {
                JSONObject jSONObject = new JSONObject(c0291h9.b);
                jSONObject.remove("preloadInfo");
                c0291h9.b = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        return this.f849a.a(c0291h9, eh);
    }

    public Xo(V8 v8) {
        this.f849a = v8;
    }
}
