package io.appmetrica.analytics.impl;

import org.json.JSONObject;
public final class C0716xk extends AbstractC0299hh {
    public C0716xk(C0442n5 c0442n5) {
        super(c0442n5);
    }

    public static final void b(C0716xk c0716xk) {
        ap apVar = c0716xk.f1024a.t;
        synchronized (apVar) {
            JSONObject a2 = apVar.f901a.a();
            if (!a2.optBoolean("referrer_handled", false)) {
                apVar.f901a.a(a2.put("referrer_handled", true));
            }
            bp bpVar = apVar.f901a;
            bp.a(bpVar.f921a);
            bp.a(bpVar.b);
        }
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        if (b()) {
            return false;
        }
        Fg u = Na.I.u();
        C0690wk c0690wk = new C0690wk(this);
        u.getClass();
        u.f554a.a(new C0508pj(c0690wk));
        return false;
    }

    public final boolean b() {
        boolean optBoolean;
        ap apVar = this.f1024a.t;
        synchronized (apVar) {
            optBoolean = apVar.f901a.a().optBoolean("referrer_handled", false);
        }
        return optBoolean;
    }
}
