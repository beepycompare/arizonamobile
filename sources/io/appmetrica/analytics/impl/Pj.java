package io.appmetrica.analytics.impl;
public final class Pj implements InterfaceC0474ob {
    public final String f726a;
    public final Throwable b;

    public Pj(String str, Throwable th) {
        this.f726a = str;
        this.b = th;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportError(this.f726a, this.b);
    }
}
