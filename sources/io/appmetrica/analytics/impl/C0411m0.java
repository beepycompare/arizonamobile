package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;
public final class C0411m0 {
    public final HashMap f1091a = new HashMap();

    public final synchronized C0385l0 a(C0261g5 c0261g5, PublicLogger publicLogger, C0685wf c0685wf) {
        C0385l0 c0385l0;
        c0385l0 = (C0385l0) this.f1091a.get(c0261g5.toString());
        if (c0385l0 == null) {
            C0359k0 d = c0685wf.d();
            c0385l0 = new C0385l0(d.f1063a, d.b, new Wl(publicLogger, "[App Environment]"));
            this.f1091a.put(c0261g5.toString(), c0385l0);
        }
        return c0385l0;
    }

    public final synchronized void a(C0359k0 c0359k0, C0685wf c0685wf) {
        c0685wf.a(c0359k0);
    }
}
