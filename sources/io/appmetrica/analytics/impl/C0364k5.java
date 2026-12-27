package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
public final class C0364k5 extends AbstractC0338j5 {
    public C0364k5(C0442n5 c0442n5) {
        super(c0442n5);
    }

    @Override
    public final boolean b(int i) {
        return i < 113;
    }

    @Override
    public final void c() {
        C0685wf c0685wf = this.f1050a.c;
        try {
            C0769zl c0769zl = new C0769zl(c0685wf, M2.g);
            Long b = c0769zl.c.b(C0769zl.d);
            if (b != null) {
                c0769zl.a(C0769zl.d, Long.valueOf(TimeUnit.SECONDS.toMillis(b.longValue())));
            }
            Long b2 = c0769zl.c.b(C0769zl.e);
            if (b2 != null) {
                c0769zl.a(C0769zl.e, Long.valueOf(TimeUnit.SECONDS.toMillis(b2.longValue())));
            }
        } catch (Throwable unused) {
        }
        try {
            C0769zl c0769zl2 = new C0769zl(c0685wf, "foreground");
            Long b3 = c0769zl2.c.b(C0769zl.d);
            if (b3 != null) {
                c0769zl2.a(C0769zl.d, Long.valueOf(TimeUnit.SECONDS.toMillis(b3.longValue())));
            }
            Long b4 = c0769zl2.c.b(C0769zl.e);
            if (b4 != null) {
                c0769zl2.a(C0769zl.e, Long.valueOf(TimeUnit.SECONDS.toMillis(b4.longValue())));
            }
        } catch (Throwable unused2) {
        }
    }
}
