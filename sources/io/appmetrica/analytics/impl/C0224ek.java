package io.appmetrica.analytics.impl;
public final class C0224ek implements InterfaceC0474ob {
    public final InterfaceC0612tk f974a;

    public C0224ek(InterfaceC0612tk interfaceC0612tk) {
        this.f974a = interfaceC0612tk;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        C0586sk a2 = ((Ed) this.f974a).a();
        if (a2 != null) {
            interfaceC0500pb.reportEvent(a2.f1208a, a2.b);
        }
    }
}
