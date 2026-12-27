package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
public final class C0687wh extends AbstractC0299hh {
    public C0687wh(C0442n5 c0442n5) {
        super(c0442n5);
    }

    @Override
    public final boolean a(C0236f6 c0236f6) {
        C0251fl c0251fl;
        C0743yl c0743yl;
        boolean z;
        boolean z2;
        E9 e9 = this.f1024a.n;
        C0665vl c0665vl = e9.c;
        if (c0665vl.g == 0) {
            c0251fl = c0665vl.c.a();
            C0251fl a2 = c0665vl.d.a();
            if ((c0251fl == null ? -1L : c0251fl.d) <= (a2 != null ? a2.d : -1L)) {
                c0251fl = a2;
            }
        } else {
            c0251fl = c0665vl.f;
        }
        if (c0251fl != null) {
            synchronized (c0251fl) {
                z2 = c0251fl.k;
            }
            if (z2) {
                C0691wl a3 = c0665vl.f1258a.e.a(c0251fl.d, c0251fl.c.f1045a);
                long j = c0236f6.i;
                long j2 = c0236f6.j;
                c0665vl.g = 2;
                C0251fl a4 = c0665vl.e.a(new C0277gl(j, j2, a3));
                c0665vl.f = a4;
                c0665vl.a(a4.d);
                c0743yl = C0665vl.a(c0665vl.f, j);
            } else {
                c0743yl = new C0743yl();
                c0743yl.f1307a = c0251fl.d;
                long andIncrement = c0251fl.g.getAndIncrement();
                C0769zl c0769zl = c0251fl.b;
                c0769zl.a(C0769zl.g, Long.valueOf(c0251fl.g.get()));
                c0769zl.a();
                c0743yl.b = andIncrement;
                long j3 = c0236f6.j;
                long j4 = c0236f6.i;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long seconds = timeUnit.toSeconds(j3 - c0251fl.f);
                C0769zl c0769zl2 = c0251fl.b;
                long j5 = j4 - c0251fl.e;
                c0251fl.j = j5;
                c0769zl2.a(C0769zl.e, Long.valueOf(j5));
                c0769zl2.a();
                c0743yl.c = Math.max(seconds, timeUnit.toSeconds(c0251fl.j));
                c0743yl.d = c0251fl.c.f1045a;
            }
        } else {
            c0743yl = null;
        }
        if (c0743yl != null) {
            e9.a(c0236f6, c0743yl);
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
