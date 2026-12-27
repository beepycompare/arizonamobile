package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.TimeUnit;
public final class C0613tl implements InterfaceC0577sb {
    public final C0442n5 f1226a;
    public final C0639ul b;
    public final C0769zl c;
    public final C0587sl d = C0587sl.a(Al.BACKGROUND).b().a();

    public C0613tl(C0442n5 c0442n5, C0639ul c0639ul) {
        this.f1226a = c0442n5;
        this.b = c0639ul;
        this.c = new C0769zl(c0442n5.h(), M2.g);
    }

    @Override
    public final C0251fl a() {
        return null;
    }

    @Override
    public final C0251fl a(C0277gl c0277gl) {
        String a2;
        boolean b;
        long a3 = this.b.a();
        C0769zl c0769zl = this.c;
        c0769zl.a(C0769zl.f, Long.valueOf(a3));
        c0769zl.a(C0769zl.d, Long.valueOf(c0277gl.f1008a));
        c0769zl.a(C0769zl.h, Long.valueOf(c0277gl.f1008a));
        c0769zl.a(C0769zl.i, Long.valueOf(c0277gl.b));
        c0769zl.a(C0769zl.g, 0L);
        c0769zl.a(C0769zl.j, Boolean.FALSE);
        c0769zl.a();
        C0160c7 c0160c7 = this.f1226a.e;
        Al al = Al.BACKGROUND;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(c0277gl.b);
        C0691wl c0691wl = c0277gl.c;
        c0160c7.getClass();
        K7 k7 = new K7(null, 1, null);
        Eh eh = (Eh) c0160c7.e.k.a();
        Long valueOf = Long.valueOf(a3);
        Long valueOf2 = Long.valueOf(seconds);
        if (c0691wl == null || (a2 = c0691wl.f1277a) == null) {
            a2 = L7.a(eh);
        }
        Long valueOf3 = Long.valueOf(AbstractC0409lo.a());
        C0768zk c0768zk = AbstractC0742yk.f1306a;
        synchronized (c0768zk) {
            b = c0768zk.b.b(true);
        }
        c0160c7.a(k7.fromModel(new J7(valueOf, al, a2, new I7(valueOf2, valueOf3, Boolean.valueOf(b)))));
        C0303hl c0303hl = new C0303hl(this.d);
        c0303hl.h = this.c.c.a(C0769zl.j);
        c0303hl.g = this.c.c.b(C0769zl.g);
        c0303hl.d = this.c.c.b(C0769zl.h);
        c0303hl.e = this.c.c.b(C0769zl.i);
        c0303hl.c = this.c.c.b(C0769zl.f);
        c0303hl.i = this.c.c.b(C0769zl.d);
        c0303hl.f1028a = this.c.c.b(C0769zl.e);
        return new C0251fl(this.f1226a, this.c, new C0328il(c0303hl), new SystemTimeProvider());
    }
}
