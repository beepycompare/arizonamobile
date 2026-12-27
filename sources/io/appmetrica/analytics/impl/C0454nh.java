package io.appmetrica.analytics.impl;

import org.json.JSONObject;
public final class C0454nh extends AbstractC0299hh {
    public final ap b;

    public C0454nh(C0442n5 c0442n5) {
        this(c0442n5, c0442n5.u());
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        C0442n5 c0442n5 = this.f1024a;
        if (!this.b.c()) {
            if (!this.b.d()) {
                E9 e9 = c0442n5.n;
                e9.c.b(C0236f6.a(c0236f6, Db.EVENT_TYPE_FIRST_ACTIVATION));
            }
            ap apVar = this.b;
            synchronized (apVar) {
                JSONObject a2 = apVar.f901a.a();
                if (!a2.optBoolean("first_event_done", false)) {
                    apVar.f901a.a(a2.put("first_event_done", true));
                }
                bp bpVar = apVar.f901a;
                bp.a(bpVar.f921a);
                bp.a(bpVar.b);
            }
        }
        return false;
    }

    public C0454nh(C0442n5 c0442n5, ap apVar) {
        super(c0442n5);
        this.b = apVar;
    }
}
