package io.appmetrica.analytics.impl;

import org.json.JSONObject;
public final class fp implements InterfaceC0712xg {
    public final Zo f990a;
    public final String b = "vital";

    public fp(Zo zo) {
        this.f990a = zo;
    }

    public final String a() {
        return this.b;
    }

    public final Lg b() {
        Bg b = this.f990a.b();
        if (b != null) {
            return new Kg(b);
        }
        return null;
    }

    public final boolean c() {
        boolean optBoolean;
        Zo zo = this.f990a;
        synchronized (zo) {
            optBoolean = zo.f880a.a().optBoolean("referrer_checked", false);
        }
        return optBoolean;
    }

    public final void a(Lg lg) {
        this.f990a.a(lg.a());
        Zo zo = this.f990a;
        synchronized (zo) {
            JSONObject a2 = zo.f880a.a();
            if (!a2.optBoolean("referrer_checked", false)) {
                zo.f880a.a(a2.put("referrer_checked", true));
            }
            bp bpVar = zo.f880a;
            bp.a(bpVar.f918a);
            bp.a(bpVar.b);
        }
    }
}
