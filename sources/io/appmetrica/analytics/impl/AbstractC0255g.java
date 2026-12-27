package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.TimeUnit;
public abstract class AbstractC0255g implements InterfaceC0577sb {
    public final C0442n5 f991a;
    public final C0639ul b;
    public final C0769zl c;
    public final C0587sl d;
    public final InterfaceC0500pb e;
    public final SystemTimeProvider f;

    public AbstractC0255g(C0442n5 c0442n5, C0639ul c0639ul, C0769zl c0769zl, C0587sl c0587sl, InterfaceC0500pb interfaceC0500pb, SystemTimeProvider systemTimeProvider) {
        this.f991a = c0442n5;
        this.b = c0639ul;
        this.c = c0769zl;
        this.d = c0587sl;
        this.e = interfaceC0500pb;
        this.f = systemTimeProvider;
    }

    public final C0328il b() {
        C0303hl c0303hl = new C0303hl(this.d);
        c0303hl.h = this.c.c.a(C0769zl.j);
        c0303hl.g = this.c.c.b(C0769zl.g);
        c0303hl.d = this.c.c.b(C0769zl.h);
        c0303hl.e = this.c.c.b(C0769zl.i);
        c0303hl.c = this.c.c.b(C0769zl.f);
        c0303hl.i = this.c.c.b(C0769zl.d);
        c0303hl.f1025a = this.c.c.b(C0769zl.e);
        c0303hl.j = this.c.c.a(C0769zl.k);
        return new C0328il(c0303hl);
    }

    @Override
    public final C0251fl a() {
        if (this.c.i()) {
            return new C0251fl(this.f991a, this.c, b(), this.f);
        }
        return null;
    }

    @Override
    public final C0251fl a(C0277gl c0277gl) {
        boolean b;
        if (this.c.i()) {
            this.e.reportEvent("create session with non-empty storage");
        }
        C0442n5 c0442n5 = this.f991a;
        C0769zl c0769zl = this.c;
        long a2 = this.b.a();
        C0769zl c0769zl2 = this.c;
        c0769zl2.a(C0769zl.f, Long.valueOf(a2));
        c0769zl2.a(C0769zl.d, Long.valueOf(c0277gl.f1005a));
        c0769zl2.a(C0769zl.h, Long.valueOf(c0277gl.f1005a));
        c0769zl2.a(C0769zl.i, Long.valueOf(c0277gl.b));
        c0769zl2.a(C0769zl.g, 0L);
        c0769zl2.a(C0769zl.j, Boolean.TRUE);
        c0769zl2.a();
        C0160c7 c0160c7 = this.f991a.e;
        Al al = this.d.f1206a;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(c0277gl.b);
        c0160c7.getClass();
        K7 k7 = new K7(null, 1, null);
        Long valueOf = Long.valueOf(a2);
        Long valueOf2 = Long.valueOf(seconds);
        String a3 = L7.a((Eh) c0160c7.e.k.a());
        Long valueOf3 = Long.valueOf(AbstractC0409lo.a());
        C0768zk c0768zk = AbstractC0742yk.f1303a;
        synchronized (c0768zk) {
            b = c0768zk.b.b(true);
        }
        c0160c7.a(k7.fromModel(new J7(valueOf, al, a3, new I7(valueOf2, valueOf3, Boolean.valueOf(b)))));
        return new C0251fl(c0442n5, c0769zl, b(), new SystemTimeProvider());
    }
}
