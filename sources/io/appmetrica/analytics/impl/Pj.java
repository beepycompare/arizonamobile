package io.appmetrica.analytics.impl;
public final class Pj implements InterfaceC0474ob {
    public final String f723a;
    public final Throwable b;

    public Pj(String str, Throwable th) {
        this.f723a = str;
        this.b = th;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportError(this.f723a, this.b);
    }
}
