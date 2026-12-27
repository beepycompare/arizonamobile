package io.appmetrica.analytics.impl;
public final class Kh extends AbstractC0299hh {
    public Kh(C0442n5 c0442n5) {
        super(c0442n5);
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        C0251fl c0251fl;
        ((A5) this.f1021a.p).e();
        C0665vl c0665vl = this.f1021a.j;
        synchronized (c0665vl) {
            if (c0665vl.g == 0) {
                c0251fl = c0665vl.c.a();
                C0251fl a2 = c0665vl.d.a();
                long j = -1;
                long j2 = c0251fl == null ? -1L : c0251fl.d;
                if (a2 != null) {
                    j = a2.d;
                }
                if (j2 <= j) {
                    c0251fl = a2;
                }
            } else {
                c0251fl = c0665vl.f;
            }
            if (c0251fl != null) {
                c0251fl.b();
                if (c0251fl.h) {
                    c0251fl.h = false;
                    C0769zl c0769zl = c0251fl.b;
                    c0769zl.a(C0769zl.j, Boolean.FALSE);
                    c0769zl.a();
                }
                c0665vl.g = 0;
            }
        }
        return true;
    }
}
