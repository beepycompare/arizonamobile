package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ICrashTransformer;
public abstract class AbstractC0754z6 implements InterfaceC0293hb {
    public final InterfaceC0728y6 f1315a;
    public final ICrashTransformer b;
    public final C0292ha c;

    public AbstractC0754z6(InterfaceC0728y6 interfaceC0728y6, ICrashTransformer iCrashTransformer, C0292ha c0292ha) {
        this.f1315a = interfaceC0728y6;
        this.b = iCrashTransformer;
        this.c = c0292ha;
    }

    @Override
    public final void a(Throwable th, X x) {
        if (this.f1315a.a(th)) {
            ICrashTransformer iCrashTransformer = this.b;
            if (iCrashTransformer == null || th == null || (th = iCrashTransformer.process(th)) != null) {
                C0616to a2 = AbstractC0694wo.a(th, x, null, (String) this.c.b.a(), (Boolean) this.c.c.a());
                Hc hc = (Hc) ((Vh) this).d;
                hc.f1330a.a().a(hc.b).a(a2);
            }
        }
    }

    public final InterfaceC0728y6 b() {
        return this.f1315a;
    }

    public final ICrashTransformer a() {
        return this.b;
    }
}
