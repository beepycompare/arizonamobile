package io.appmetrica.analytics.impl;
public final class C0534qj implements Hg {
    public final Hg f1171a;

    public C0534qj(Hg hg) {
        this.f1171a = hg;
    }

    @Override
    public final String a() {
        return this.f1171a.a();
    }

    @Override
    public final void a(Dg dg) {
        try {
            this.f1171a.a(dg);
        } catch (Throwable th) {
            String str = "Failed to request " + this.f1171a.a() + " referrer";
            C0535qk c0535qk = Oj.f710a;
            c0535qk.getClass();
            c0535qk.a(new Pj(str, th));
            dg.a(new Jg(str, th));
        }
    }
}
