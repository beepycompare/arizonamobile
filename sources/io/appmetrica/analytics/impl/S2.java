package io.appmetrica.analytics.impl;
public abstract class S2 {
    public final AbstractC0272gg f763a;
    public final InterfaceC0267gb b;

    public S2(AbstractC0272gg abstractC0272gg, InterfaceC0267gb interfaceC0267gb) {
        this.f763a = abstractC0272gg;
        this.b = interfaceC0267gb;
    }

    public final boolean a(C0236f6 c0236f6, R2 r2) {
        for (Object obj : ((C0498p9) this.f763a.a(c0236f6.d)).f1152a) {
            if (r2.a(obj, c0236f6)) {
                return true;
            }
        }
        return false;
    }

    public final AbstractC0272gg b() {
        return this.f763a;
    }

    public final InterfaceC0267gb a() {
        return this.b;
    }
}
